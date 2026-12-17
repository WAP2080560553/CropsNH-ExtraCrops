package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Charmed wheat. Drops two MagicBees otherworldly combs ({@code comb} meta 3).
 */
public class CropCharmedWheat extends ExtraCropBaseWheat {

    public CropCharmedWheat() {
        super("charmedWheat", new Color(0x48EEEC), new Color(0xFF9D60), VoltageIndex.EV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 3);
        addProduct(comb);
        addProductCatalyst(comb);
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
