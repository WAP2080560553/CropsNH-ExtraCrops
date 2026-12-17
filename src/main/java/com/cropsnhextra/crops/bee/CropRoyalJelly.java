package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Royal jelly crop.
 *
 * <p>
 * Drops two Forestry royal jelly. It is bred from honey and beeswax and sits at LV with them.
 */
public class CropRoyalJelly extends ExtraCropBaseBee {

    public CropRoyalJelly() {
        super("royalJelly", new Color(0xE8C040), new Color(0xFFF0A0), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("Forestry", "royalJelly", 2, 0);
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
