package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Infinity crop. Infinity has no block or ore form, so the crop has no sub-soil requirement and grows on plain stone. Bred from the infinity catalyst crop and the star wart, the final crop of the set.
 */
public class CropInfinity extends ExtraCropBaseMineral {

    public CropInfinity() {
        super(
            "infinity",
            Materials.Infinity,
            ExtraMaterialLeafVariants.infinityLeaf,
            null,
            new Color(0xFFE9A8),
            new Color(0xFFFFFF),
            VoltageIndex.UEV);
    }

    @Override
    public int getTier() {
        return 22;
    }

    @Override
    public int getGrowthDuration() {
        return 3000;
    }
}
