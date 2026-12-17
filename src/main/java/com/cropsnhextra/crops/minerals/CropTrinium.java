package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Trinium crop. Grows on a trinium block and drops four trinium leaves. Bred from the rare earth crop and the indium crop, the LuV structural metal of the late game.
 */
public class CropTrinium extends ExtraCropBaseMineral {

    public CropTrinium() {
        super(
            "trinium",
            Materials.Trinium,
            ExtraMaterialLeafVariants.triniumLeaf,
            ExtraSubSoils.trinium,
            new Color(0xC8C8D2),
            new Color(0xE3E3E8),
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
