package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Propolis crop.
 *
 * <p>
 * Drops two Forestry propolis. It is the resinous bee product, bred from beeswax and the sticky cane.
 */
public class CropPropolis extends ExtraCropBaseBee {

    public CropPropolis() {
        super("propolis", new Color(0x8B5A2B), new Color(0xC89A5A), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("Forestry", "propolis", 2, 0);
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
