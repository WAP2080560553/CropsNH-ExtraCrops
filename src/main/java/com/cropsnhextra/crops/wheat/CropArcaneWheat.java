package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Arcane wheat. Besides two vanilla wheat it drops two MagicBees enchanting drops ({@code drop} meta 0). Its mutation
 * gets a second, moon-phase-limited entry so breeding succeeds twice as often during the waxing gibbous phase, the
 * Arcane bee's favourite.
 */
public class CropArcaneWheat extends ExtraCropBaseWheat {

    public CropArcaneWheat() {
        super("arcaneWheat", new Color(0xD242DF), new Color(0xFF9D60), VoltageIndex.EV);
        ItemStack drop = ExtraCropUtils.modItem("MagicBees", "drop", 2, 0);
        addProduct(drop);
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
