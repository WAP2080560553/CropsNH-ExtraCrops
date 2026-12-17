package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Beeswax crop.
 *
 * <p>
 * Drops two Forestry beeswax. Beeswax is the basic wax used in apiculture recipes, so the crop sits at LV as the
 * first solid bee product.
 */
public class CropBeeswax extends ExtraCropBaseBee {

    public CropBeeswax() {
        super("beeswax", new Color(0xE8A820), new Color(0xFFD966), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("Forestry", "beeswax", 2, 0);
        addProduct(drop);
        addProductCatalyst(drop);
    }

    @Override
    public int getTier() {
        return 4;
    }

    @Override
    public int getGrowthDuration() {
        return 1000;
    }
}
