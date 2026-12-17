package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Energetic alloy crop.
 *
 * <p>
 * Energetic alloy is a GT material with dust and ingots but no ore and no metal block, so the crop has no sub-soil
 * requirement and grows on plain stone. A harvest drops four energetic alloy leaves, each of which centrifuges into
 * nine dust. It is bred from the gold ore berry and the glowflower, the gold and the glowing heat of its recipe.
 */
public class CropEnergeticAlloy extends ExtraCropBaseMineral {

    public CropEnergeticAlloy() {
        super(
            "energeticAlloy",
            Materials.EnergeticAlloy,
            ExtraMaterialLeafVariants.energeticAlloyLeaf,
            null,
            new Color(0xFF8C19),
            new Color(0xFFD08A),
            VoltageIndex.HV);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
