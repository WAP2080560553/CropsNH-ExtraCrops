package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Indium crop.
 *
 * <p>
 * Grows on an indium block and drops four indium leaves. It is bred from the neodymium crop and the star wart, the
 * rare earth line and the end material indium is recovered from. EV, and the parent of the later naquadah crop.
 */
public class CropIndium extends ExtraCropBaseMineral {

    public CropIndium() {
        super(
            "indium",
            Materials.Indium,
            ExtraMaterialLeafVariants.indiumLeaf,
            ExtraSubSoils.indium,
            new Color(0x400080),
            new Color(0x9A66CC),
            VoltageIndex.EV);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }
}
