package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Kevlar crop. Kevlar has no block or ore form, so the crop has no sub-soil requirement and grows on plain stone. Bred from the neutronium crop and the shimmerleaf, the UV polymer.
 */
public class CropKevlar extends ExtraCropBaseMineral {

    public CropKevlar() {
        super(
            "kevlar",
            Materials.Kevlar,
            ExtraMaterialLeafVariants.kevlarLeaf,
            null,
            new Color(0xF0F078),
            new Color(0xF7F7BB),
            VoltageIndex.UV);
    }

    @Override
    public int getTier() {
        return 18;
    }

    @Override
    public int getGrowthDuration() {
        return 2600;
    }
}
