package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Eldritch wheat. Besides two vanilla wheat it drops two shimmerleaf, the Thaumcraft plant item.
 */
public class CropEldritchWheat extends ExtraCropBaseWheat {

    public CropEldritchWheat() {
        super("eldritchWheat", new Color(0x8D75A0), new Color(0xFF9D60), VoltageIndex.HV);
        ItemStack shimmerleaf = ExtraCropUtils.modItem("Thaumcraft", "blockCustomPlant", 2, 2);
        addProduct(shimmerleaf);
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
