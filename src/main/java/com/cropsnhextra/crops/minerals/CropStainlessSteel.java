package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.crops.ExtraSubSoils;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Stainless steel crop.
 *
 * <p>
 * Grows on a stainless steel block and drops four stainless steel leaves. Stainless steel is the chrome and magnesium
 * alloy, so the crop is bred from the chrome crop and the magnesium crop.
 */
public class CropStainlessSteel extends ExtraCropBaseMineral {

    public CropStainlessSteel() {
        super(
            "stainlessSteel",
            Materials.StainlessSteel,
            ExtraMaterialLeafVariants.stainlessSteelLeaf,
            ExtraSubSoils.stainlessSteel,
            new Color(0x9AA6B8),
            new Color(0xE0E8F0),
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
