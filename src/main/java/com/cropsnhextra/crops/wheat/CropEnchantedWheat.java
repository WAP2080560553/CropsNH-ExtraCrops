package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Enchanted wheat. Drops two MagicBees otherworldly combs ({@code comb} meta 3) and, as a specialty drop, two
 * enchanting drops ({@code drop} meta 0) at 9%, like the Enchanted bee.
 */
public class CropEnchantedWheat extends ExtraCropBaseWheat {

    public CropEnchantedWheat() {
        super("enchantedWheat", new Color(0x18E726), new Color(0xFF9D60), VoltageIndex.EV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 3);
        addProduct(comb);
        addProductCatalyst(comb);
        ItemStack drop = ExtraCropUtils.modItem("magicbees", "drop", 2, 0);
        addProduct(drop, 900);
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
