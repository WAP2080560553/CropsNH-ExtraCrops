package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Mysterious wheat. Besides two vanilla wheat it drops two Thaumium nuggets, the GregTech form of Thaumcraft's
 * Thaumium nugget.
 */
public class CropMysteriousWheat extends ExtraCropBaseWheat {

    public CropMysteriousWheat() {
        super("mysteriousWheat", new Color(0x762BC2), new Color(0xFF9D60), VoltageIndex.HV);
        addProduct(ExtraCropUtils.nugget(Materials.Thaumium, 2));
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
