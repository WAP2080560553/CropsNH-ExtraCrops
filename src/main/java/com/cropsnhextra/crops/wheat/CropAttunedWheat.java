package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Attuned wheat, the entry crop of the Thaumcraft wheat line.
 *
 * <p>
 * Drops two MagicBees mundane combs ({@code comb} meta 0). In the bee line Attuned is the deep-hive species; here it
 * is the first cross of the base mod's wheat and mana bean.
 */
public class CropAttunedWheat extends ExtraCropBaseWheat {

    public CropAttunedWheat() {
        super("attunedWheat", new Color(0x0086A8), new Color(0x8D75A0), VoltageIndex.HV);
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
