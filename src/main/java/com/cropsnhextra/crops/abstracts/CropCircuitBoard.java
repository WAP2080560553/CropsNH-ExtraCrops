package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import com.cropsnhextra.crops.CircuitBoardData;
import com.cropsnhextra.crops.CircuitBoardTier;
import com.cropsnhextra.crops.ExtraCircuitAssemblers;
import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.farming.requirements.CircuitAssemblerGrowthRequirement;
import com.cropsnhextra.farming.requirements.NanochipAssemblyComplexGrowthRequirement;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.IAdditionalCropData;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.ISeedStats;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.tileentity.TileEntityCropSticks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraftforge.common.BiomeDictionary;

/**
 * Base class for the circuit board crops (0.3.7).
 *
 * <p>
 * One crop exists per GregTech voltage tier (ULV .. MAX). A circuit board is planted by using it directly on crop
 * sticks; the crop has no breeding recipe, cannot crossbreed, and only grows while a GregTech circuit assembler of at
 * least the board's voltage tier sits directly below the sand (UXV and above need a Nanochip Assembly Complex
 * controller instead). Harvesting drops one or two of the exact board item that was planted.
 *
 * <p>
 * Growth is rendered as eight stages using six stage sprites per tier, following EnderIOAddons' capacitor crop: stages
 * 0-2 share the small stage0 sprite, stages 3-7 grow through stage1 .. stage5, and stage1-5 carry .mcmeta animation for
 * glow and energy particles.
 */
public class CropCircuitBoard extends ExtraCropCard {

    private static final int GROWTH_DURATION = 1200;
    private static final int CROP_TIER = 8;
    private static final float DROP_CHANCE = 1.0f;
    private static final int MAX_STAGE = 7;
    private static final int STAGE_TEXTURE_COUNT = 6;
    private static final int[] STAGE_TEXTURES = { 0, 0, 0, 1, 2, 3, 4, 5 };

    protected final int tier;

    public CropCircuitBoard(String id, int tier) {
        super(id, new Color(ExtraCropBaseBatteryBerry.tierColor(tier)), new Color(lighten(ExtraCropBaseBatteryBerry.tierColor(tier))));
        this.tier = tier;
        this.setMachineBreedingTier(tier);
        this.addLikedBiomes(BiomeDictionary.Type.HOT, BiomeDictionary.Type.WASTELAND);
        if (ExtraCircuitAssemblers.usesNanochipAssemblyComplex(tier)) {
            this.addGrowthRequirement(new NanochipAssemblyComplexGrowthRequirement());
        } else {
            this.addGrowthRequirement(new CircuitAssemblerGrowthRequirement(tier));
        }

        for (String oreName : CircuitBoardTier.getOreNames(tier)) {
            this.addAlternateSeed(oreName);
        }
    }

    public int getBoardTier() {
        return this.tier;
    }

    @Override
    public int getTier() {
        return CROP_TIER;
    }

    @Override
    public PlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }

    @Override
    public int getGrowthDuration() {
        return GROWTH_DURATION;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.sand;
    }

    @Override
    public float getDropChance() {
        return DROP_CHANCE;
    }

    @Override
    public float getCrossingThreshold() {
        return -1.0f;
    }

    @Override
    public float getBreedingThreshold() {
        return -1.0f;
    }

    @Override
    public boolean hideFromNEI() {
        return true;
    }

    @Override
    public ItemStack getSeedItem(ISeedStats stats) {
        ItemStack board = CircuitBoardTier.getRepresentativeBoard(this.tier);
        if (board != null) {
            board.stackSize = 1;
            return board;
        }
        return super.getSeedItem(stats);
    }

    @Override
    public IAdditionalCropData readAdditionalData(NBTTagCompound nbt) {
        return nbt == null ? null : new CircuitBoardData(nbt);
    }

    @Override
    public void onHarvest(ICropStickTile te) {
        if (te == null) {
            return;
        }
        ItemStack board = getPlantedBoard(te);
        if (board == null) {
            return;
        }
        int count = 1;
        if (te instanceof TileEntityCropSticks) {
            World world = ((TileEntityCropSticks) te).getWorldObj();
            if (world != null && world.rand.nextInt(2) == 0) {
                count = 2;
            }
        }
        ItemStack drop = board.copy();
        drop.stackSize = count;
        te.dropItem(drop);
        CircuitBoardData data = getBoardData(te);
        if (data != null) {
            data.setHarvested(true);
        }
    }

    @Override
    public void onRemoved(ICropStickTile te) {
        CircuitBoardData data = getBoardData(te);
        if (data == null || data.isHarvested()) {
            return;
        }
        ItemStack board = getPlantedBoard(te);
        if (board != null) {
            data.setHarvested(true);
            te.dropItem(board);
        }
    }

    @Override
    public void onGrowthTick(ICropStickTile te) {
        CircuitBoardData data = getBoardData(te);
        if (data != null && data.isHarvested() && te.getGrowthProgress() > 0) {
            data.setHarvested(false);
        }
    }

    private CircuitBoardData getBoardData(ICropStickTile te) {
        if (te == null) return null;
        IAdditionalCropData data = te.getAdditionalCropData();
        return data instanceof CircuitBoardData ? (CircuitBoardData) data : null;
    }

    private ItemStack getPlantedBoard(ICropStickTile te) {
        CircuitBoardData data = getBoardData(te);
        if (data != null) {
            ItemStack stored = data.getBoard();
            if (stored != null && CircuitBoardTier.getTier(stored) == this.tier) {
                return stored;
            }
        }
        return CircuitBoardTier.getRepresentativeBoard(this.tier);
    }

    @Override
    public int getMinGrowthStage() {
        return 0;
    }

    @Override
    public int getMaxGrowthStage() {
        return MAX_STAGE;
    }

    @Override
    public int getSpriteIndex(ICropStickTile te) {
        if (te == null) return 0;
        if (te.isMature()) return MAX_STAGE;
        float progress = Math.max(0.0f, Math.min(1.0f, te.getGrowthPercent()));
        return Math.min(MAX_STAGE, (int) (progress * (MAX_STAGE + 1)));
    }

    @Override
    @SideOnly(Side.CLIENT)
    protected IIcon[] registerTextures(IIconRegister register) {
        IIcon[] stageIcons = new IIcon[STAGE_TEXTURE_COUNT];
        for (int i = 0; i < STAGE_TEXTURE_COUNT; i++) {
            stageIcons[i] = register.registerIcon(this.getBaseTexturePath() + "stage" + i);
        }
        IIcon[] result = new IIcon[STAGE_TEXTURES.length];
        for (int i = 0; i < STAGE_TEXTURES.length; i++) {
            result[i] = stageIcons[STAGE_TEXTURES[i]];
        }
        return result;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getSprite(ICropStickTile te) {
        if (this.sprites == null || this.sprites.length < MAX_STAGE + 1) return null;
        return this.sprites[getSpriteIndex(te)];
    }

    private static int lighten(int color) {
        int r = Math.min(255, ((color >> 16) & 0xFF) + 70);
        int g = Math.min(255, ((color >> 8) & 0xFF) + 70);
        int b = Math.min(255, (color & 0xFF) + 70);
        return (r << 16) | (g << 8) | b;
    }
}
