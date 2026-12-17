package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Ethereal wheat. Drops two MagicBees occult combs ({@code comb} meta 2) and two otherworldly combs
 * ({@code comb} meta 3), the two products of the Ethereal bee.
 */
public class CropEtherealWheat extends ExtraCropBaseWheat {

    public CropEtherealWheat() {
        super("etherealWheat", new Color(0xBA3B3B), new Color(0xEFF8FF), VoltageIndex.IV);
        ItemStack occult = ExtraCropUtils.modItem("magicbees", "comb", 2, 2);
        addProduct(occult);
        addProductCatalyst(occult);
        ItemStack otherworldly = ExtraCropUtils.modItem("magicbees", "comb", 2, 3);
        addProduct(otherworldly);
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
