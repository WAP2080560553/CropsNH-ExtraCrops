package com.cropsnhextra.handler;

import java.util.ArrayList;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;

import com.cropsnhextra.crops.CircuitBoardData;
import com.cropsnhextra.crops.CircuitBoardTier;
import com.cropsnhextra.crops.ExtraCircuitAssemblers;
import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.crops.abstracts.CropCircuitBoard;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.api.ISeedData;
import com.gtnewhorizon.cropsnh.init.CropsNHBlocks;
import com.gtnewhorizon.cropsnh.farming.SeedData;
import com.gtnewhorizon.cropsnh.farming.SeedStats;
import com.gtnewhorizon.cropsnh.tileentity.TileEntityCropSticks;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;

/**
 * Plants circuit board crops by using a circuit board item directly on crop sticks.
 *
 * <p>
 * CropsNH's crop stick interaction plants any registered alternate seed without calling a crop card hook, so this
 * handler intercepts the server-side right click first. It verifies the sand soil and the circuit assembler below the
 * sand, plants the crop, records the exact board stack in the crop's additional data, and cancels the event so CropsNH
 * does not plant a second time.
 */
public class CircuitBoardPlantingHandler {

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.world == null || event.world.isRemote || event.entityPlayer == null) return;
        if (event.action == PlayerInteractEvent.Action.LEFT_CLICK_BLOCK) {
            handleLeftClick(event);
            return;
        }
        if (event.action != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK) return;

        EntityPlayer player = event.entityPlayer;
        ItemStack held = player.getHeldItem();
        int boardTier = CircuitBoardTier.getTier(held);
        if (boardTier < 0) return;

        World world = event.world;
        if (world.getBlock(event.x, event.y, event.z) != CropsNHBlocks.blockCropSticks) return;
        TileEntity tile = world.getTileEntity(event.x, event.y, event.z);
        if (!(tile instanceof TileEntityCropSticks)) return;
        TileEntityCropSticks crop = (TileEntityCropSticks) tile;
        if (!crop.canPlantSeed()) return;

        ICropCard card = CircuitBoardTier.cropForTier(boardTier);
        if (card == null) return;
        if (!crop.isValidSoilForCrop(card)) {
            // Let CropsNH send its normal wrong-soil message.
            return;
        }
        if (ExtraCircuitAssemblers.usesNanochipAssemblyComplex(boardTier)) {
            if (!ExtraCircuitAssemblers.hasNanochipAssemblyComplexBelow(world, event.x, event.y, event.z)) {
                player.addChatMessage(new ChatComponentTranslation("cropsnhextra_circuitBoard.nanochipMissing"));
                event.setCanceled(true);
                return;
            }
        } else if (!ExtraCircuitAssemblers.hasCircuitAssemblerBelow(world, event.x, event.y, event.z, boardTier)) {
            int minTier = ExtraCircuitAssemblers.getMinAssemblerTier(boardTier);
            player.addChatMessage(
                new ChatComponentTranslation(
                    "cropsnhextra_circuitBoard.assemblerMissing",
                    ExtraSoils.tierName(minTier)));
            event.setCanceled(true);
            return;
        }

        ItemStack seedStack = held.copy();
        seedStack.stackSize = 1;
        ISeedData seedData = new SeedData(card, SeedStats.DEFAULT_ANALYZED, seedStack);
        crop.plantSeed(seedData);
        crop.setAdditionalCropData(new CircuitBoardData(held));
        crop.updateState();
        crop.playPlantingSound();
        crop.areGrowthRequirementsMet();

        if (!player.capabilities.isCreativeMode) {
            held.stackSize--;
            if (held.stackSize <= 0) {
                player.inventory.setInventorySlotContents(player.inventory.currentItem, null);
            }
        }
        event.setCanceled(true);
    }

    private void handleLeftClick(PlayerInteractEvent event) {
        if (event.world.getBlock(event.x, event.y, event.z) != CropsNHBlocks.blockCropSticks) return;
        TileEntity tile = event.world.getTileEntity(event.x, event.y, event.z);
        if (!(tile instanceof TileEntityCropSticks)) return;
        TileEntityCropSticks crop = (TileEntityCropSticks) tile;
        if (!isCircuitCrop(crop)) return;
        event.setCanceled(true);
        removeCircuitCrop(crop);
    }

    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        if (event.world == null || event.world.isRemote) return;
        if (event.block != CropsNHBlocks.blockCropSticks) return;
        TileEntity tile = event.world.getTileEntity(event.x, event.y, event.z);
        if (!(tile instanceof TileEntityCropSticks)) return;
        TileEntityCropSticks crop = (TileEntityCropSticks) tile;
        if (!isCircuitCrop(crop)) return;
        event.setCanceled(true);
        int sticks = crop.isCrossCrop() ? 2 : 1;
        removeCircuitCrop(crop);
        crop.dropItem(new ItemStack(CropsNHBlocks.blockCropSticks, sticks));
        event.world.setBlockToAir(event.x, event.y, event.z);
        event.world.removeTileEntity(event.x, event.y, event.z);
    }

    @SubscribeEvent
    public void onHarvestDrops(BlockEvent.HarvestDropsEvent event) {
        if (event.world == null || event.world.isRemote) return;
        if (event.block != CropsNHBlocks.blockCropSticks) return;
        TileEntity tile = event.world.getTileEntity(event.x, event.y, event.z);
        if (!(tile instanceof TileEntityCropSticks)) return;
        TileEntityCropSticks crop = (TileEntityCropSticks) tile;
        if (!isCircuitCrop(crop)) return;

        event.drops.removeIf(stack -> stack != null && CircuitBoardTier.isCircuitBoard(stack));
        CircuitBoardData data = getBoardData(crop);
        if (data != null && !data.isHarvested()) {
            ItemStack board = data.getBoard();
            if (board != null && CircuitBoardTier.getTier(board) == ((CropCircuitBoard) crop.getSeed().getCrop()).getBoardTier()) {
                data.setHarvested(true);
                event.drops.add(board);
            }
        }
    }

    private boolean isCircuitCrop(TileEntityCropSticks crop) {
        return crop.hasCrop() && crop.getSeed() != null && crop.getSeed().getCrop() instanceof CropCircuitBoard;
    }

    private CircuitBoardData getBoardData(TileEntityCropSticks crop) {
        if (crop.getAdditionalCropData() instanceof CircuitBoardData) {
            return (CircuitBoardData) crop.getAdditionalCropData();
        }
        return null;
    }

    private void removeCircuitCrop(TileEntityCropSticks crop) {
        if (crop.canHarvest()) {
            ArrayList<ItemStack> drops = crop.harvest(1.0d);
            if (drops != null) {
                for (ItemStack drop : drops) {
                    crop.dropItem(drop);
                }
            }
            crop.playHarvestSound();
        }
        crop.clear();
        crop.playCropRemovalSound();
    }
}
