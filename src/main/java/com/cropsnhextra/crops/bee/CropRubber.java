package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Rubber crop.
 *
 * <p>
 * Drops two IC2 rubber. Rubber is the sticky tree product, so the crop is bred from the sticky cane and the oil berry.
 */
public class CropRubber extends ExtraCropBaseBee {

    public CropRubber() {
        super("rubber", new Color(0x2E2E2E), new Color(0x555555), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("IC2", "itemRubber", 2, 0);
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
