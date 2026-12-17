package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Infinity catalyst crop. Grows on an infinity catalyst block (it has an ore form) and drops four infinity catalyst leaves. Bred from the cosmic neutronium crop and the sulfur flower, the first half of the UEV endgame pair.
 */
public class CropInfinityCatalyst extends ExtraCropBaseMineral {

    public CropInfinityCatalyst() {
        super(
            "infinityCatalyst",
            Materials.InfinityCatalyst,
            ExtraMaterialLeafVariants.infinityCatalystLeaf,
            ExtraSubSoils.infinityCatalyst,
            new Color(0xC8C8C8),
            new Color(0xE8E8E8),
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
