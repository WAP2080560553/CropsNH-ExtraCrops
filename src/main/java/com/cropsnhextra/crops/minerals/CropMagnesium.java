package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.gtnewhorizon.cropsnh.api.CropsNHSubSoilTypes;

import gregtech.api.enums.Materials;

/**
 * Magnesium crop.
 *
 * <p>
 * Magnesium reuses {@code CropsNHSubSoilTypes.magnesium}, the second of the two base mod sub-soils that no base mod crop
 * uses. Magnesium is an aluminium chain input, so the crop sits at tier 6 and produces nine dust per harvest.
 */
public class CropMagnesium extends ExtraCropBaseMineral {

    public CropMagnesium() {
        super(
            "magnesium",
            Materials.Magnesium,
            CropsNHSubSoilTypes.magnesium,
            new Color(0xD8D8D8),
            new Color(0xF8F8F8));

        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.DRY);
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
