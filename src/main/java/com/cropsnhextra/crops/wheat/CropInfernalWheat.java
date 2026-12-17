package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Infernal wheat. Drops two MagicBees molten combs ({@code comb} meta 1), the Infernal bee's product, and keeps the
 * Infernal bee's aggressive trait: walking over the crop hurts like the bee's territory does.
 */
public class CropInfernalWheat extends ExtraCropBaseWheat {

    public CropInfernalWheat() {
        super("infernalWheat", new Color(0xFF1C1C), new Color(0x960F00), VoltageIndex.IV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 1);
        addProduct(comb);
        addProductCatalyst(comb);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }

    @Override
    public float getEntityDamage() {
        return 1.0f;
    }
}
