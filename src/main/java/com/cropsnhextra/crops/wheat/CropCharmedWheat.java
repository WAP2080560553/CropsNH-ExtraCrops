package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Charmed wheat. Besides two vanilla wheat it drops two Ichorium nuggets with a 10% chance.
 */
public class CropCharmedWheat extends ExtraCropBaseWheat {

    public CropCharmedWheat() {
        super("charmedWheat", new Color(0x48EEEC), new Color(0xFF9D60), VoltageIndex.EV);
        addProduct(ExtraCropUtils.nugget(Materials.Ichorium, 2), 1000);
    }

    @Override
    public int getTier() {
        return 9;
    }

    @Override
    public int getGrowthDuration() {
        return 1500;
    }
}
