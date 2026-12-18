package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import gregtech.api.enums.VoltageIndex;

/**
 * Infernal wheat. Besides two vanilla wheat it drops netherrack, blaze powder and ghast tears, each with a 20% chance,
 * and keeps the Infernal bee's aggressive trait: walking over the crop hurts like the bee's territory does.
 */
public class CropInfernalWheat extends ExtraCropBaseWheat {

    public CropInfernalWheat() {
        super("infernalWheat", new Color(0xFF1C1C), new Color(0x960F00), VoltageIndex.IV);
        addProduct(new ItemStack(Blocks.netherrack, 1), 2000);
        addProduct(new ItemStack(Items.blaze_powder, 1), 2000);
        addProduct(new ItemStack(Items.ghast_tear, 1), 2000);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }

    @Override
    public float getEntityDamage() {
        return 1.0f;
    }
}
