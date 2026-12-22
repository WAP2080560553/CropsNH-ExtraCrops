package com.cropsnhextra.generators;

import java.util.Locale;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.items.ItemElectricSolid;
import com.cropsnhextra.loaders.ExtraGeneratorLoader;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Textures.BlockIcons;
import gregtech.api.interfaces.ITexture;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.implementations.MTEBasicGenerator;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.render.TextureFactory;

/**
 * Single-block plant battery generator (LV to IV).
 *
 * <p>
 * It is a {@link MTEBasicGenerator} so it reuses the combustion generator GUI and fuel handling, and it copies the
 * diesel generator's casing textures. The only fuel it accepts is the battery berry juice (and the solid electricity
 * item) of its own voltage tier: every tier has its own fuel recipe map. The efficiency drops as the tier rises (200 %
 * at LV down to 40 % at IV).
 */
@IMetaTileEntity.SkipGenerateDescription
public class MTEPlantBatteryGenerator extends MTEBasicGenerator {

    private final int voltageIndex;

    public MTEPlantBatteryGenerator(int aID, int aVoltageIndex) {
        super(
            aID,
            "cropsnhextra.plantbatterygenerator." + ExtraSoils.tierName(aVoltageIndex).toLowerCase(Locale.ROOT),
            ExtraSoils.tierName(aVoltageIndex) + " Plant Battery Generator",
            aVoltageIndex,
            (String) null,
            new ITexture[0]);
        this.voltageIndex = aVoltageIndex;
    }

    public MTEPlantBatteryGenerator(String aName, int aTier, String[] aDescriptionArray, ITexture[][][] aTextures) {
        super(aName, aTier, aDescriptionArray, aTextures);
        this.voltageIndex = aTier;
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
        return new MTEPlantBatteryGenerator(mName, mTier, mDescriptionArray, mTextures);
    }

    @Override
    public String getLocalNameKey() {
        return "cropsnhextra.generators.plantBatteryGenerator." + ExtraSoils.tierName(voltageIndex).toLowerCase(Locale.ROOT)
            + ".name";
    }

    @Override
    public RecipeMap<?> getRecipeMap() {
        return ExtraGeneratorLoader.getFuelMap(voltageIndex);
    }

    @Override
    public int getEfficiency() {
        return ExtraGeneratorLoader.singleBlockEfficiency(voltageIndex);
    }

    @Override
    public int getPollution() {
        return 0;
    }

    /**
     * Only the electric solid item of this tier is a solid fuel; everything else has to be fluid fuel (the juice) or is
     * rejected.
     */
    @Override
    public boolean solidFuelOverride(ItemStack aStack) {
        return aStack != null && aStack.getItem() instanceof ItemElectricSolid;
    }

    /**
     * One electric solid item of this tier releases 40,000 * V[tier] EU, so the internal buffer has to hold a full
     * item's worth; otherwise the excess would be lost when the item is consumed.
     */
    @Override
    public long maxEUStore() {
        return 40_000L * GTValues.V[voltageIndex] * getEfficiency() / 100;
    }

    @Override
    protected String[] getTooltipLines() {
        return new String[] { StatCollector.translateToLocal("cropsnhextra.generators.plantBatteryGenerator.tooltip") };
    }

    @Override
    public ITexture[] getFront(byte aColor) {
        return new ITexture[] { super.getFront(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_FRONT),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_FRONT_GLOW)
                    .glow()
                    .build()),
            BlockIcons.OVERLAYS_ENERGY_OUT[mTier + 1] };
    }

    @Override
    public ITexture[] getBack(byte aColor) {
        return new ITexture[] { super.getBack(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_BACK),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_BACK_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getBottom(byte aColor) {
        return new ITexture[] { super.getBottom(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_BOTTOM),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_BOTTOM_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getTop(byte aColor) {
        return new ITexture[] { super.getTop(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_TOP),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_TOP_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getSides(byte aColor) {
        return new ITexture[] { super.getSides(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_SIDE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_SIDE_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getFrontActive(byte aColor) {
        return new ITexture[] { super.getFrontActive(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_FRONT_ACTIVE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_FRONT_ACTIVE_GLOW)
                    .glow()
                    .build()),
            BlockIcons.OVERLAYS_ENERGY_OUT[mTier + 1] };
    }

    @Override
    public ITexture[] getBackActive(byte aColor) {
        return new ITexture[] { super.getBackActive(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_BACK_ACTIVE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_BACK_ACTIVE_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getBottomActive(byte aColor) {
        return new ITexture[] { super.getBottomActive(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_BOTTOM_ACTIVE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_BOTTOM_ACTIVE_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getTopActive(byte aColor) {
        return new ITexture[] { super.getTopActive(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_TOP_ACTIVE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_TOP_ACTIVE_GLOW)
                    .glow()
                    .build()) };
    }

    @Override
    public ITexture[] getSidesActive(byte aColor) {
        return new ITexture[] { super.getSidesActive(aColor)[0],
            TextureFactory.of(
                TextureFactory.of(BlockIcons.DIESEL_GENERATOR_SIDE_ACTIVE),
                TextureFactory.builder()
                    .addIcon(BlockIcons.DIESEL_GENERATOR_SIDE_ACTIVE_GLOW)
                    .glow()
                    .build()) };
    }
}
