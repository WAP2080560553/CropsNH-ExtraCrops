package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Supernatural wheat. Besides two vanilla wheat it drops six Ichorium nuggets with a 10% chance and one MagicBees
 * pollen ({@code pollen} meta 0). Its mutation gets a second, moon-phase-limited entry so breeding succeeds twice as
 * often during the waning phase, the Supernatural bee's favourite.
 */
public class CropSupernaturalWheat extends ExtraCropBaseWheat {

    public CropSupernaturalWheat() {
        super("supernaturalWheat", new Color(0xFF9D60), new Color(0xBA3B3B), VoltageIndex.EV);
        addProduct(ExtraCropUtils.nugget(Materials.Ichorium, 6), 1000);
        ItemStack pollen = ExtraCropUtils.modItem("MagicBees", "pollen", 1, 0);
        addProduct(pollen);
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
