package com.cropsnhextra.items;

import java.util.Locale;

import net.minecraft.item.Item;

import com.cropsnhextra.reference.ExtraReference;

import com.gtnewhorizon.cropsnh.creativetab.CropsNHTab;

/**
 * The solid electricity item dropped by the battery berries (one per voltage tier, LV .. MAX). It is a plain item with
 * no block form; its texture is stone tinted with the voltage tier's colour.
 */
public class ItemElectricSolid extends Item {

    public ItemElectricSolid(String tierName) {
        this.setUnlocalizedName(ExtraReference.MOD_ID + ".electricSolid." + tierName.toLowerCase(Locale.ROOT));
        this.setTextureName(ExtraReference.MOD_ID + ":electricSolid" + tierName);
        this.setCreativeTab(CropsNHTab.cropsNHTab);
    }
}
