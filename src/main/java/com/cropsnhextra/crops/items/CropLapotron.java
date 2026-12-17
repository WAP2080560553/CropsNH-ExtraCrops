package com.cropsnhextra.crops.items;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Lapotron crop.
 *
 * <p>
 * Drops two IC2 lapotron crystals. Lapotron is an item rather than a GregTech material, so it follows the item crop
 * shape: it grows on dirt and grass and its product doubles as the seed duplication catalyst. It is bred from the
 * lazulia crop and the energetic alloy crop, the lapis line and the energy store. EV.
 */
public class CropLapotron extends ExtraCropBaseBee {

    public CropLapotron() {
        super("lapotron", new Color(0x2E6FCC), new Color(0x8FB8FF), VoltageIndex.EV);
        ItemStack drop = ExtraCropUtils.modItem("IC2", "itemBatLamaCrystal", 2, 0);
        addProduct(drop);
        addProductCatalyst(drop);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }
}
