package com.cropsnhextra.crops.items;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.ISeedShape;
import com.gtnewhorizon.cropsnh.api.SeedShape;

import gregtech.api.enums.VoltageIndex;

/**
 * Large black lotus crop.
 *
 * <p>
 * A waterlily-shaped flower whose sprites are the base mod's waterlily recoloured to Botania's black lotus palette. It
 * is bred from waterlily and oxeye daisy through the normal crossing route and the black mutation pool, and drops the
 * unplaceable large black lotus item, which is also its seed duplication catalyst.
 */
public class CropLargeBlackLotus extends ExtraCropCard {

    public CropLargeBlackLotus() {
        super("largeBlackLotus", new Color(0x0A0E11), new Color(0x151626));
        this.setMachineBreedingTier(VoltageIndex.LV);
        ItemStack drop = ExtraItems.getLargeBlackLotusStack(2);
        ExtraCropUtils.addDrop(this, drop, 100_00);
        ItemStack catalyst = drop.copy();
        catalyst.stackSize = 1;
        this.addDuplicationCatalyst(catalyst);
    }

    @Override
    public int getTier() {
        return 2;
    }

    @Override
    public int getGrowthDuration() {
        return 600;
    }

    @Override
    public ISeedShape getSeedShape() {
        return SeedShape.flower;
    }

    @Override
    public int getMaxGrowthStage() {
        return 3;
    }
}
