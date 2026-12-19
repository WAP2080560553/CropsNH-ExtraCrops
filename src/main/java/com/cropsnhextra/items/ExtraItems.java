package com.cropsnhextra.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraSoils;

import cpw.mods.fml.common.registry.GameRegistry;

/**
 * Items added by this addon that are not crop drops handled through CropsNH's material leaf item.
 */
public final class ExtraItems {

    /** First voltage index with an electric solid (LV). */
    private static final int FIRST_VOLTAGE_INDEX = 1;
    /** Number of voltage tiers with an electric solid (LV .. MAX). */
    private static final int TIER_COUNT = 14;

    private static final Item[] ELECTRIC_SOLIDS = new Item[TIER_COUNT];

    private ExtraItems() {}

    public static void preInit() {
        for (int i = 0; i < TIER_COUNT; i++) {
            int voltageIndex = FIRST_VOLTAGE_INDEX + i;
            String tierName = ExtraSoils.tierName(voltageIndex);
            Item item = new ItemElectricSolid(tierName);
            GameRegistry.registerItem(item, "electricSolid" + tierName);
            ELECTRIC_SOLIDS[i] = item;
        }
    }

    /** The electric solid item of {@code voltageIndex} (LV .. MAX). */
    public static Item getElectricSolid(int voltageIndex) {
        return ELECTRIC_SOLIDS[voltageIndex - FIRST_VOLTAGE_INDEX];
    }

    /** A stack of {@code amount} electric solids of {@code voltageIndex} (LV .. MAX). */
    public static ItemStack getElectricSolidStack(int voltageIndex, int amount) {
        return new ItemStack(getElectricSolid(voltageIndex), amount);
    }
}
