package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Europium crop. Grows on a europium block and drops four europium leaves. Bred from the rare earth crop and the star wart, the LuV phosphor of the rare earth line.
 */
public class CropEuropium extends ExtraCropBaseMineral {

    public CropEuropium() {
        super(
            "europium",
            Materials.Europium,
            ExtraMaterialLeafVariants.europiumLeaf,
            ExtraSubSoils.europium,
            new Color(0xF6B5FF),
            new Color(0xFADAFF),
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
