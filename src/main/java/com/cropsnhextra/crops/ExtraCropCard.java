package com.cropsnhextra.crops;

import java.awt.Color;
import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IIcon;

import com.cropsnhextra.farming.requirements.BatteryBoxGrowthRequirement;
import com.cropsnhextra.farming.requirements.CircuitAssemblerGrowthRequirement;
import com.cropsnhextra.farming.requirements.NanochipAssemblyComplexGrowthRequirement;
import com.cropsnhextra.reference.ExtraReference;
import com.gtnewhorizon.cropsnh.api.CropCard;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IGrowthRequirement;
import com.gtnewhorizon.cropsnh.api.ISeedStats;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.init.CropsNHItems;
import com.gtnewhorizon.cropsnh.reference.Names;
import com.gtnewhorizon.cropsnh.utility.CropsNHUtils;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.VoltageIndex;

/**
 * Base class for every crop added by this addon.
 *
 * <p>
 * This is a re-implementation of CropsNH's own {@code NHCropCard}. It cannot be reused directly because that class hard
 * codes {@code Reference.MOD_ID} ("cropsnh") into the crop id and the texture path, which would put addon crops into the
 * base mod's namespace and make them collide with future base mod crops. Everything below therefore takes the namespace
 * from {@link ExtraReference#MOD_ID} instead.
 *
 * <p>
 * CropsNH looks crops up by id through {@code CropRegistry}, and the id is also the NBT tag written into every seed, so
 * it has to stay stable across versions: it is derived from the {@code id} passed to the constructor and must never
 * change once a crop has shipped.
 */
public abstract class ExtraCropCard extends CropCard {

    /** Id without the namespace, also used for the texture directory and the lang key. */
    protected final String internalId;

    /** Growth stage sprites, filled in by {@link #registerSprites(IIconRegister)} on the client. */
    protected IIcon[] sprites = null;

    private List<ItemStack> cachedSoils = null;
    private List<ItemStack> cachedSubSoils = null;

    /** Voltage tier of the crop breeder recipe. CropsNH's own crops default to MV; subclasses override it. */
    protected int machineBreedingTier = VoltageIndex.MV;

    public ExtraCropCard(String id, Color color1, Color color2) {
        super(ExtraReference.MOD_ID, id, color1.getRGB(), color2.getRGB());
        this.internalId = id;
    }

    // region defaults

    @Override
    public String getCreator() {
        return ExtraReference.MOD_NAME;
    }

    @Override
    public String getUnlocalizedName() {
        return ExtraReference.MOD_ID + "_crops." + this.internalId;
    }

    @Override
    public int getMachineBreedingRecipeTier() {
        return this.machineBreedingTier;
    }

    /** Sets the voltage tier of the crop breeder recipe; chainable for use from constructors. */
    public ExtraCropCard setMachineBreedingTier(int tier) {
        this.machineBreedingTier = tier;
        return this;
    }

    @Override
    public int getGrowthDuration() {
        return 600 * this.getTier();
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.farmland;
    }

    /** Convenience alias so subclasses read the same as the base mod's crops. */
    public CropCard addSubSoilRequirement(SubSoilRequirement req) {
        this.growthRequirements.add(req);
        return this;
    }

    // endregion defaults

    // region seeds

    @Override
    public ItemStack getSeedItem(ISeedStats stats) {
        ItemStack seed = new ItemStack(CropsNHItems.genericSeed, 1);
        seed.setTagCompound(writeNBT(this, stats));
        return seed;
    }

    /**
     * Builds the NBT tag CropsNH's generic seed reads back.
     *
     * <p>
     * The tag key is the crop id exactly as returned by {@link ICropCard#getId()}, so it already carries the namespace
     * and seeds from this addon are distinguishable from base mod seeds without any extra marker.
     */
    public static NBTTagCompound writeNBT(ICropCard cc, ISeedStats stats) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setString(Names.NBT.crop, cc.getId());
        if (stats != null) {
            stats.writeToNBT(tag);
        }
        return tag;
    }

    // endregion seeds

    // region texturing

    /**
     * First growth stage that has its own texture.
     *
     * <p>
     * CropsNH renders stages {@code minGrowthStage..maxGrowthStage} inclusive, so a crop with the default values needs
     * four textures named {@code 1.png} through {@code 4.png}.
     */
    public int getMinGrowthStage() {
        return 1;
    }

    /**
     * Last growth stage that has its own texture.
     */
    public int getMaxGrowthStage() {
        return 4;
    }

    /**
     * Directory holding the growth stage textures, relative to {@code textures/blocks/} in this mod's assets.
     */
    protected String getBaseTexturePath() {
        return ExtraReference.MOD_ID + ":crops/" + this.internalId + "/";
    }

    /**
     * Binds one icon per growth stage.
     *
     * <p>
     * The returned array is indexed from zero while the file names start at {@link #getMinGrowthStage()}, matching the
     * base mod's convention. {@link #getSpriteIndex(ICropStickTile)} does the reverse mapping.
     */
    protected IIcon[] registerTextures(IIconRegister register) {
        int min = this.getMinGrowthStage();
        int max = this.getMaxGrowthStage();
        IIcon[] ret = new IIcon[(max + 1) - min];
        int j = 0;
        for (int i = min; i <= max; i++) {
            ret[j++] = register.registerIcon(this.getBaseTexturePath() + i);
        }
        return ret;
    }

    @Override
    public void registerSprites(IIconRegister register) {
        this.sprites = this.registerTextures(register);
    }

    @Override
    public int getSpriteIndex(ICropStickTile te) {
        int max = this.getMaxGrowthStage() - 1;
        int prog = te.getGrowthProgress();
        int dur = this.getGrowthDuration();
        if (prog >= dur) return max;
        return Math.max(0, prog * max / dur);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getSprite(ICropStickTile te) {
        if (this.sprites == null || this.sprites.length < 2) return null;
        int maxSpriteIndex = this.sprites.length - 1;
        if (te.isMature()) return this.sprites[maxSpriteIndex];
        int spriteIndex = Math.max(0, Math.min(maxSpriteIndex, (int) Math.floor(te.getGrowthPercent() * maxSpriteIndex)));
        return this.sprites[spriteIndex];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon[] getSprites() {
        return this.sprites;
    }

    // endregion texturing

    // region NEI

    @Override
    public List<ItemStack> getSoilsForNEI(boolean useCache) {
        if (useCache && this.cachedSoils != null) return this.cachedSoils;
        List<ItemStack> stacks = this.getSoilTypes()
            .getNEIItemList()
            .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
        CropsNHUtils.deduplicateItemList(stacks);
        return this.cachedSoils = stacks;
    }

    @Override
    public List<ItemStack> getSubSoilsForNEI(boolean useCache) {
        if (useCache && this.cachedSubSoils != null) return this.cachedSubSoils;
        List<ItemStack> stacks = new java.util.ArrayList<>();
        for (IGrowthRequirement req : this.growthRequirements) {
            if (req instanceof SubSoilRequirement) {
                stacks.addAll(((SubSoilRequirement) req).getItemsForNEI());
            } else if (req instanceof BatteryBoxGrowthRequirement) {
                stacks.addAll(
                    ExtraSoils.getBatteryBufferItems(((BatteryBoxGrowthRequirement) req).getVoltageIndex()));
            } else if (req instanceof CircuitAssemblerGrowthRequirement) {
                stacks.addAll(
                    ExtraCircuitAssemblers
                        .getCircuitAssemblerItems(((CircuitAssemblerGrowthRequirement) req).getMinAssemblerTier()));
            } else if (req instanceof NanochipAssemblyComplexGrowthRequirement) {
                stacks.addAll(ExtraCircuitAssemblers.getNanochipAssemblyComplexItems());
            }
        }
        CropsNHUtils.deduplicateItemList(stacks);
        return this.cachedSubSoils = stacks;
    }

    // endregion NEI
}
