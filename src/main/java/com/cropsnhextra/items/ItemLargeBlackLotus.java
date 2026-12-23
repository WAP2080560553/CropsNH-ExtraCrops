package com.cropsnhextra.items;

import net.minecraft.item.Item;

import com.cropsnhextra.reference.ExtraReference;

import com.gtnewhorizon.cropsnh.creativetab.CropsNHTab;

/**
 * The large black lotus dropped by the large black lotus crop. It is a plain item with no block form; a shapeless
 * recipe breaks it down into Botania black lotuses.
 */
public class ItemLargeBlackLotus extends Item {

    public ItemLargeBlackLotus() {
        this.setUnlocalizedName(ExtraReference.MOD_ID + ".largeBlackLotus");
        this.setTextureName(ExtraReference.MOD_ID + ":largeBlackLotus");
        this.setCreativeTab(CropsNHTab.cropsNHTab);
    }
}
