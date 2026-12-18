package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;

/**
 * Shared implementation for the wheat-styled crops added in 0.0.16: the twelve MagicBees Thaumcraft species and the
 * Empowering wheat.
 *
 * <p>
 * All of them are item crops: the product is an item from another mod resolved by registry name (MagicBees combs,
 * drops, wax and pollen, Thaumcraft shimmerleaf and mana beans, GregTech Thaumium and Ichorium nuggets) or a vanilla
 * item, so the addon keeps no compile-time dependency on those mods. Unlike the bee crops they grow on farmland like
 * the base mod's wheat. Every harvest yields two vanilla wheat, plus the crop's own themed drops.
 */
public abstract class ExtraCropBaseWheat extends ExtraCropCard {

    protected ExtraCropBaseWheat(String id, Color color1, Color color2, int breedingTier) {
        super(id, color1, color2);
        this.setMachineBreedingTier(breedingTier);
        // Every wheat crop drops two vanilla wheat as its base harvest.
        ExtraCropUtils.addDrop(this, new ItemStack(Items.wheat, 2), 100_00);
    }

    /** Adds a drop at full chance, skipping it when the item is absent. */
    protected void addProduct(ItemStack stack) {
        addProduct(stack, 100_00);
    }

    /** Adds a drop at the given chance in ten-thousandths, skipping it when the item is absent. */
    protected void addProduct(ItemStack stack, int chance) {
        ExtraCropUtils.addDrop(this, stack, chance);
    }
}
