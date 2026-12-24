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
 * Blood berry crop (0.3.6, only with Blood Magic).
 *
 * <p>
 * A berry crop in the same tier as the other berries. Its drop is the blood berry item, which adds blood to a nearby
 * Blood Altar when used.
 */
public class CropBloodBerry extends ExtraCropCard {

    public CropBloodBerry() {
        super("bloodBerry", new Color(0x9C0A3A), new Color(0xE03A72));
        this.setMachineBreedingTier(VoltageIndex.MV);
        ItemStack drop = ExtraItems.getBloodBerryStack(2);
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
