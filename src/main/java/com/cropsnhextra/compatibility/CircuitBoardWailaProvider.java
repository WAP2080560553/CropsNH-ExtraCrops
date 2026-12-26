package com.cropsnhextra.compatibility;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import com.cropsnhextra.crops.CircuitBoardData;
import com.cropsnhextra.crops.CircuitBoardTier;
import com.cropsnhextra.crops.abstracts.CropCircuitBoard;
import com.gtnewhorizon.cropsnh.tileentity.TileEntityCropSticks;

import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.impl.ModuleRegistrar;

/**
 * Shows the exact circuit board planted in a circuit-board crop in WAILA.
 *
 * <p>
 * {@link TileEntityCropSticks#getSeedStack()} returns the crop card's representative board because CropsNH does not
 * store the full seed stack in its seed data. The exact board is persisted in {@link CircuitBoardData}, so this
 * provider reads it from the synced tile data/NBT and takes precedence over CropsNH's stack provider.
 */
public class CircuitBoardWailaProvider implements IWailaDataProvider {

    public static void register(IWailaRegistrar registrar) {
        CircuitBoardWailaProvider provider = new CircuitBoardWailaProvider();
        registrar.registerStackProvider(provider, TileEntityCropSticks.class);
        if (registrar instanceof ModuleRegistrar) {
            ArrayList<IWailaDataProvider> list = ((ModuleRegistrar) registrar).stackBlockProviders
                .get(TileEntityCropSticks.class);
            if (list != null) {
                list.remove(provider);
                list.add(0, provider);
            }
        }
    }

    @Override
    public ItemStack getWailaStack(IWailaDataAccessor accessor, IWailaConfigHandler config) {
        TileEntity tile = accessor.getTileEntity();
        if (tile instanceof TileEntityCropSticks) {
            TileEntityCropSticks crop = (TileEntityCropSticks) tile;
            if (crop.getSeed() == null || !(crop.getSeed().getCrop() instanceof CropCircuitBoard)) {
                return null;
            }
            if (crop.getAdditionalCropData() instanceof CircuitBoardData) {
                ItemStack board = ((CircuitBoardData) crop.getAdditionalCropData()).getBoard();
                if (board != null && CircuitBoardTier.isCircuitBoard(board)) {
                    return board;
                }
            }
        }
        NBTTagCompound tag = accessor.getNBTData();
        if (tag != null && tag.hasKey("extra", 10)) {
            NBTTagCompound extra = tag.getCompoundTag("extra");
            if (extra.hasKey("board", 10)) {
                ItemStack board = ItemStack.loadItemStackFromNBT(extra.getCompoundTag("board"));
                if (board != null && CircuitBoardTier.isCircuitBoard(board)) {
                    return board;
                }
            }
        }
        return null;
    }

    @Override
    public List<String> getWailaHead(ItemStack itemStack, List<String> currentTip, IWailaDataAccessor accessor,
        IWailaConfigHandler config) {
        return currentTip;
    }

    @Override
    public List<String> getWailaBody(ItemStack itemStack, List<String> currentTip, IWailaDataAccessor accessor,
        IWailaConfigHandler config) {
        return currentTip;
    }

    @Override
    public List<String> getWailaTail(ItemStack itemStack, List<String> currentTip, IWailaDataAccessor accessor,
        IWailaConfigHandler config) {
        return currentTip;
    }

    @Override
    public NBTTagCompound getNBTData(EntityPlayerMP player, TileEntity te, NBTTagCompound tag, World world, int x,
        int y, int z) {
        return tag;
    }
}
