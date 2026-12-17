package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Quantium crop.
 *
 * <p>
 * Grows on a quantium ore block and drops four quantium leaves. It is bred from the naquadah crop and the shimmerleaf,
 * the IV metal line and the glowing leaf. IV, the second of the two endgame metals.
 */
public class CropQuantium extends ExtraCropBaseMineral {

    public CropQuantium() {
        super(
            "quantium",
            Materials.Quantium,
            ExtraMaterialLeafVariants.quantiumLeaf,
            ExtraSubSoils.quantium,
            new Color(0x00D10B),
            new Color(0x7CF08A),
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
