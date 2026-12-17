package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Borax crop.
 *
 * <p>
 * Borax is a salt, so the crop is themed after the base mod's SaltyRoot and grows in dry, sandy biomes. It is the
 * cheapest entry point of this addon's mineral line and unlocks boron processing without a trip to a salt vein.
 */
public class CropBorax extends ExtraCropBaseMineral {

    public CropBorax() {
        super(
            "borax",
            Materials.Borax,
            ExtraMaterialLeafVariants.boraxLeaf,
            ExtraSubSoils.borax,
            new Color(0xE8E4D8),
            new Color(0xFFFFFF),
            VoltageIndex.LV);
        this.addLikedBiomes(BiomeDictionary.Type.SANDY, BiomeDictionary.Type.DRY);
    }

    @Override
    public int getTier() {
        return 3;
    }

    @Override
    public int getGrowthDuration() {
        return 1000;
    }
}
