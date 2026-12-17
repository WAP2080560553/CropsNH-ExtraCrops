package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Enchanting drops crop.
 *
 * <p>
 * Drops two MagicBees enchanting drops ({@code drop} meta 0), the MagicBees bee product used for enchanting.
 */
public class CropEnchantingDrops extends ExtraCropBaseBee {

    public CropEnchantingDrops() {
        super("enchantingDrops", new Color(0x4A90D9), new Color(0xA0D0FF), VoltageIndex.MV);
        ItemStack drop = ExtraCropUtils.modItem("magicbees", "drop", 2, 0);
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
