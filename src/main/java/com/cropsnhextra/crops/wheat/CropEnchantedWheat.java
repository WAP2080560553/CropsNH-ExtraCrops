package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Enchanted wheat. Besides two vanilla wheat it drops four Ichorium nuggets with a 10% chance and six Thaumium
 * nuggets with a 50% chance.
 */
public class CropEnchantedWheat extends ExtraCropBaseWheat {

    public CropEnchantedWheat() {
        super("enchantedWheat", new Color(0x18E726), new Color(0xFF9D60), VoltageIndex.EV);
        addProduct(ExtraCropUtils.nugget(Materials.Ichorium, 4), 1000);
        addProduct(ExtraCropUtils.nugget(Materials.Thaumium, 6), 5000);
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
