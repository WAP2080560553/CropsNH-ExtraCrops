package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Ethereal wheat. Besides two vanilla wheat it drops eight Ichorium nuggets with a 30% chance and nine Thaumium
 * nuggets with a 70% chance.
 */
public class CropEtherealWheat extends ExtraCropBaseWheat {

    public CropEtherealWheat() {
        super("etherealWheat", new Color(0xBA3B3B), new Color(0xEFF8FF), VoltageIndex.IV);
        addProduct(ExtraCropUtils.nugget(Materials.Ichorium, 8), 3000);
        addProduct(ExtraCropUtils.nugget(Materials.Thaumium, 9), 7000);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
