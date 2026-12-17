package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Neodymium crop.
 *
 * <p>
 * Grows on a neodymium block and drops four neodymium leaves. Neodymium is the rare earth that opens the HV line, so
 * the crop is bred from the fluorine berry and the chrome crop. The first step of the rare earth chain, it sits at HV.
 */
public class CropNeodymium extends ExtraCropBaseMineral {

    public CropNeodymium() {
        super(
            "neodymium",
            Materials.Neodymium,
            ExtraMaterialLeafVariants.neodymiumLeaf,
            ExtraSubSoils.neodymium,
            new Color(0x646464),
            new Color(0xB8B8B8),
            VoltageIndex.HV);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
