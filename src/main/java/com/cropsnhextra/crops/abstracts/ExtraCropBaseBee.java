package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;

/**
 * Shared implementation for the crops whose product is an item from another mod rather than a GregTech material:
 * honey, beeswax, royal jelly, pollen, propolis, silk, rubber and the Thaumcraft and MagicBees drops.
 *
 * <p>
 * Items are resolved by registry name so the addon needs no compile-time dependency on Forestry, IC2, Thaumcraft or
 * MagicBees. A missing item is skipped with a log line instead of breaking the crop list, the same way the GregTech
 * material lookups behave.
 *
 * <p>
 * These crops are machine-bred only and grow on dirt and grass, because none of the products comes from a mineral.
 */
public abstract class ExtraCropBaseBee extends ExtraCropCard {

    protected ExtraCropBaseBee(String id, Color color1, Color color2, int breedingTier) {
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

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.dirtGrass;
    }
}
