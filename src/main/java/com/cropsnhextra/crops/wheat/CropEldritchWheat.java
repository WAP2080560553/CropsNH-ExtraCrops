package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Eldritch wheat. Drops two MagicBees mundane combs ({@code comb} meta 0), the same product as the Eldritch bee's
 * base comb.
 */
public class CropEldritchWheat extends ExtraCropBaseWheat {

    public CropEldritchWheat() {
        super("eldritchWheat", new Color(0x8D75A0), new Color(0xFF9D60), VoltageIndex.HV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 0);
        addProduct(comb);
        addProductCatalyst(comb);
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
