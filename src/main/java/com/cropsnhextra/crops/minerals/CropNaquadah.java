package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Naquadah crop.
 *
 * <p>
 * Grows on a naquadah block and drops four naquadah leaves. It is bred from the indium crop and the star wart, the
 * EV metal line extended with the end flower. IV, the first of the two endgame metals.
 */
public class CropNaquadah extends ExtraCropBaseMineral {

    public CropNaquadah() {
        super(
            "naquadah",
            Materials.Naquadah,
            ExtraMaterialLeafVariants.naquadahLeaf,
            ExtraSubSoils.naquadah,
            new Color(0x323232),
            new Color(0x808080),
            VoltageIndex.IV);
    }

    @Override
    public int getTier() {
        return 12;
    }

    @Override
    public int getGrowthDuration() {
        return 2000;
    }
}
