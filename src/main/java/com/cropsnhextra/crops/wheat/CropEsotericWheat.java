package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Esoteric wheat. Drops two MagicBees occult combs ({@code comb} meta 2), matching the Esoteric bee's product.
 */
public class CropEsotericWheat extends ExtraCropBaseWheat {

    public CropEsotericWheat() {
        super("esotericWheat", new Color(0xFF9D60), new Color(0x762BC2), VoltageIndex.HV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 2);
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
