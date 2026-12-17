package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;

/**
 * Shared implementation for the wheat-styled crops added in 0.0.16: the twelve MagicBees Thaumcraft species and the
 * Empowering wheat.
 *
 * <p>
 * All of them are item crops in the same sense as {@link ExtraCropBaseBee}: the product is an item from another mod
 * (MagicBees combs, drops and pollen, or Forestry crystalline pollen) resolved by registry name so the addon keeps no
 * compile-time dependency on those mods. Unlike the bee crops they grow on farmland like the base mod's wheat, and
 * their products use the standard two-item drop.
 */
public abstract class ExtraCropBaseWheat extends ExtraCropCard {

    protected ExtraCropBaseWheat(String id, Color color1, Color color2, int breedingTier) {
        super(id, color1, color2);
        this.setMachineBreedingTier(breedingTier);
    }

    /** Adds the standard two-item drop at full chance, skipping it when the item is absent. */
    protected void addProduct(ItemStack stack) {
        if (stack == null) return;
        ItemStack drop = stack.copy();
        drop.stackSize = 2;
        ExtraCropUtils.addDrop(this, drop, 100_00);
    }

    /** Adds a drop at the given chance in ten-thousandths, skipping it when the item is absent. */
    protected void addProduct(ItemStack stack, int chance) {
        ExtraCropUtils.addDrop(this, stack, chance);
    }

    /** Adds the product as a single-item seed duplication catalyst when it is present. */
    protected void addProductCatalyst(ItemStack stack) {
        if (stack == null) return;
        ItemStack catalyst = stack.copy();
        catalyst.stackSize = 1;
        this.addDuplicationCatalyst(catalyst);
    }
}
