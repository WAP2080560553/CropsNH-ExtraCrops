package com.cropsnhextra.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraSoils;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;

/**
 * Items added by this addon that are not crop drops handled through CropsNH's material leaf item.
 */
public final class ExtraItems {

    /** First voltage index with an electric solid (LV). */
    private static final int FIRST_VOLTAGE_INDEX = 1;
    /** Number of voltage tiers with an electric solid (LV .. IV). */
    private static final int TIER_COUNT = 5;

    private static final Item[] ELECTRIC_SOLIDS = new Item[TIER_COUNT];

    private static Item LARGE_BLACK_LOTUS;
    private static Item BLOOD_BERRY;
    private static Item LP_BERRY;

    private ExtraItems() {}

    public static void preInit() {
        for (int i = 0; i < TIER_COUNT; i++) {
            int voltageIndex = FIRST_VOLTAGE_INDEX + i;
            String tierName = ExtraSoils.tierName(voltageIndex);
            Item item = new ItemElectricSolid(tierName);
            GameRegistry.registerItem(item, "electricSolid" + tierName);
            ELECTRIC_SOLIDS[i] = item;
        }
        if (Loader.isModLoaded("Botania")) {
            LARGE_BLACK_LOTUS = new ItemLargeBlackLotus();
            GameRegistry.registerItem(LARGE_BLACK_LOTUS, "largeBlackLotus");
        }
        if (Loader.isModLoaded("AWWayofTime")) {
            BLOOD_BERRY = new ItemBloodBerry();
            GameRegistry.registerItem(BLOOD_BERRY, "bloodBerry");
            LP_BERRY = new ItemLpBerry();
            GameRegistry.registerItem(LP_BERRY, "lpBerry");
        }
    }

    /** The electric solid item of {@code voltageIndex} (LV .. IV). */
    public static Item getElectricSolid(int voltageIndex) {
        return ELECTRIC_SOLIDS[voltageIndex - FIRST_VOLTAGE_INDEX];
    }

    /** A stack of {@code amount} electric solids of {@code voltageIndex} (LV .. IV). */
    public static ItemStack getElectricSolidStack(int voltageIndex, int amount) {
        return new ItemStack(getElectricSolid(voltageIndex), amount);
    }

    /** A stack of {@code amount} large black lotuses, or null when Botania is not installed. */
    public static ItemStack getLargeBlackLotusStack(int amount) {
        return LARGE_BLACK_LOTUS == null ? null : new ItemStack(LARGE_BLACK_LOTUS, amount);
    }

    /** A stack of {@code amount} blood berries, or null when Blood Magic is not installed. */
    public static ItemStack getBloodBerryStack(int amount) {
        return BLOOD_BERRY == null ? null : new ItemStack(BLOOD_BERRY, amount);
    }

    /** A stack of {@code amount} LP berries, or null when Blood Magic is not installed. */
    public static ItemStack getLpBerryStack(int amount) {
        return LP_BERRY == null ? null : new ItemStack(LP_BERRY, amount);
    }
}
