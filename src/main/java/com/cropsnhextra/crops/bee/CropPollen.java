package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Pollen crop.
 *
 * <p>
 * Drops two Forestry pollen clusters. Pollen is a flower product, so the crop is also part of the flower pool.
 */
public class CropPollen extends ExtraCropBaseBee {

    public CropPollen() {
        super("pollen", new Color(0xC8D040), new Color(0xE8F080), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("Forestry", "pollen", 2, 0);
        addProduct(drop);
        addProductCatalyst(drop);
    }

    @Override
    public int getTier() {
        return 3;
    }

    @Override
    public int getGrowthDuration() {
        return 800;
    }
}
