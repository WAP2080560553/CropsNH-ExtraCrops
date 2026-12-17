package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Rare earth concentrate crop. The dust-only concentrate has no block form (and no ore), so the crop has no sub-soil requirement and grows on plain stone. It is the LuV entry point of the rare earth chain, bred from the neodymium crop and the sulfur flower, and harvests into four leaves that centrifuge into nine dust each.
 */
public class CropRareEarth extends ExtraCropBaseMineral {

    public CropRareEarth() {
        super(
            "rareEarth",
            Materials.RareEarth,
            ExtraMaterialLeafVariants.rareEarthLeaf,
            null,
            new Color(0x808064),
            new Color(0xBFBFB1),
            VoltageIndex.LuV);
    }

    @Override
    public int getTier() {
        return 14;
    }

    @Override
    public int getGrowthDuration() {
        return 2200;
    }
}
