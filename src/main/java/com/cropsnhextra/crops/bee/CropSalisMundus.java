package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Salis Mundus crop.
 *
 * <p>
 * Drops two Thaumcraft salis mundus ({@code ItemResource} meta 14), the basic Thaumcraft crafting catalyst.
 */
public class CropSalisMundus extends ExtraCropBaseBee {

    public CropSalisMundus() {
        super("salisMundus", new Color(0xD8C060), new Color(0xFFF0A0), VoltageIndex.MV);
        ItemStack drop = ExtraCropUtils.modItem("Thaumcraft", "ItemResource", 2, 14);
        addProduct(drop);
        addProductCatalyst(drop);
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }
}
