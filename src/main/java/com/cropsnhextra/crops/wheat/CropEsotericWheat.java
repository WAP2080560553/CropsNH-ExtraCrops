package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Esoteric wheat. Besides two vanilla wheat it drops two MagicBees magic wax ({@code wax} meta 0).
 */
public class CropEsotericWheat extends ExtraCropBaseWheat {

    public CropEsotericWheat() {
        super("esotericWheat", new Color(0xFF9D60), new Color(0x762BC2), VoltageIndex.HV);
        ItemStack wax = ExtraCropUtils.modItem("MagicBees", "wax", 2, 0);
        addProduct(wax);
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
