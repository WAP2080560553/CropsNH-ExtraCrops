package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.crops.ExtraSubSoils;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Dark steel crop.
 *
 * <p>
 * Grows on a dark steel block and drops four dark steel leaves. Dark steel is the Ender IO alloy, so the crop is bred
 * from firestone and the corpse plant.
 */
public class CropDarkSteel extends ExtraCropBaseMineral {

    public CropDarkSteel() {
        super(
            "darkSteel",
            Materials.DarkSteel,
            ExtraMaterialLeafVariants.darkSteelLeaf,
            ExtraSubSoils.darkSteel,
            new Color(0x3A3A46),
            new Color(0x6E6E80),
            VoltageIndex.MV);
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
