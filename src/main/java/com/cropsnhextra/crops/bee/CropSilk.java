package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Silk crop.
 *
 * <p>
 * Drops two Forestry silk wisps ({@code craftingMaterial} meta 2), the string-like bee product.
 */
public class CropSilk extends ExtraCropBaseBee {

    public CropSilk() {
        super("silk", new Color(0xE8E8E8), new Color(0xFFFFFF), VoltageIndex.LV);
        ItemStack drop = ExtraCropUtils.modItem("Forestry", "craftingMaterial", 2, 2);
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
