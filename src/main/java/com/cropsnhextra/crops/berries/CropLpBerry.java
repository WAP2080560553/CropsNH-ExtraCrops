package com.cropsnhextra.crops.berries;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;

import gregtech.api.enums.VoltageIndex;

/**
 * LP berry crop (0.3.6, only with Blood Magic).
 *
 * <p>
 * A berry crop in the same tier as the other berries. Its drop is the LP berry item, which adds 1000 LP to the
 * player's soul network when eaten.
 */
public class CropLpBerry extends ExtraCropCard {

    public CropLpBerry() {
        super("lpBerry", new Color(0xC2186E), new Color(0xFF6AB8));
        this.setMachineBreedingTier(VoltageIndex.MV);
        ItemStack drop = ExtraItems.getLpBerryStack(2);
        ExtraCropUtils.addDrop(this, drop, 100_00);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.oil;
    }
}
