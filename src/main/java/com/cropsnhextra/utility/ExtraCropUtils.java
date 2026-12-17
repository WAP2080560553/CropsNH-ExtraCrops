package com.cropsnhextra.utility;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import com.gtnewhorizon.cropsnh.api.CropCard;
import com.gtnewhorizon.cropsnh.utility.CropsNHUtils;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

/**
 * Null-safe wrappers around the {@link CropCard} builder methods.
 *
 * <p>
 * {@code CropCard.addDrop(null, ...)} throws when CropsNH runs with its panic flag on, and
 * {@code addDuplicationCatalyst(String, int)} silently registers an entry that will never resolve when the ore
 * dictionary is empty. Both are easy to trip over from an addon, because whether a given GregTech material actually has
 * a gem or nugget variant depends on which mods are installed. Everything here checks first and logs instead.
 */
public final class ExtraCropUtils {

    /** How many material leaves a solid crop drops per harvest. One leaf centrifuges into nine dust. */
    public static final int LEAF_DROP_AMOUNT = 4;

    private ExtraCropUtils() {}

    // region item lookups

    /** Dust of {@code material}, or null when the material has no dust variant. */
    public static ItemStack dust(Materials material, int amount) {
        return lookup(OrePrefixes.dust, material, amount);
    }

    /** Gem of {@code material}, or null when the material has no gem variant. */
    public static ItemStack gem(Materials material, int amount) {
        return lookup(OrePrefixes.gem, material, amount);
    }

    /** Nugget of {@code material}, or null when the material has no nugget variant. */
    public static ItemStack nugget(Materials material, int amount) {
        return lookup(OrePrefixes.nugget, material, amount);
    }

    /** Chunk of {@code material}, or null when the material has no such variant. */
    public static ItemStack rawOre(Materials material, int amount) {
        return lookup(OrePrefixes.rawOre, material, amount);
    }

    /**
     * Looks up an item by registry name in another mod without creating a hard compile-time dependency.
     *
     * @param modId  mod id owning the item
     * @param name   item registry name
     * @param amount stack size
     * @param meta   metadata value
     * @return the stack, or null when the mod or item is absent
     */
    public static ItemStack modItem(String modId, String name, int amount, int meta) {
        Item item = GameRegistry.findItem(modId, name);
        if (item == null) return null;
        ItemStack stack = new ItemStack(item, amount, meta);
        return CropsNHUtils.isStackInvalid(stack) ? null : stack;
    }

    private static ItemStack lookup(OrePrefixes prefix, Materials material, int amount) {
        if (material == null || material == Materials._NULL) return null;
        ItemStack stack = GTOreDictUnificator.get(prefix, material, amount);
        return CropsNHUtils.isStackInvalid(stack) ? null : stack;
    }

    // endregion item lookups

    // region builder wrappers

    /**
     * Adds a drop unless the stack could not be resolved.
     *
     * @param card   crop being built
     * @param stack  stack to drop, may be null
     * @param chance drop chance in ten-thousandths, matching {@link CropCard#addDrop(ItemStack, int)}
     * @return true when the drop was registered
     */
    public static boolean addDrop(CropCard card, ItemStack stack, int chance) {
        if (CropsNHUtils.isStackInvalid(stack)) {
            LogHelper.debug("Skipping unresolvable drop for crop " + card.getId());
            return false;
        }
        card.addDrop(stack, chance);
        return true;
    }

    /**
     * Adds an ore dictionary duplication catalyst, but only when the entry actually contains something.
     *
     * <p>
     * An empty ore dictionary would otherwise be registered as a catalyst that no seed generator recipe can ever
     * resolve, which shows up as a broken NEI page rather than an error.
     */
    public static boolean addCatalyst(CropCard card, String oreDict, int count) {
        if (oreDict == null || OreDictionary.getOres(oreDict, false)
            .isEmpty()) {
            LogHelper.debug("Skipping empty duplication catalyst " + oreDict + " for crop " + card.getId());
            return false;
        }
        card.addDuplicationCatalyst(oreDict, count);
        return true;
    }

    /**
     * Registers every ore dictionary form of a material as a duplication catalyst.
     *
     * <p>
     * Which of dust, gem, nugget, ingot and raw ore exist varies per material, so each one is probed individually.
     * Order matters only for NEI presentation; the seed generator accepts any of them.
     */
    public static void addMaterialCatalysts(CropCard card, Materials material) {
        if (material == null || material == Materials._NULL) return;
        addCatalyst(card, "dust" + material.mName, 1);
        addCatalyst(card, "gem" + material.mName, 1);
        addCatalyst(card, "nugget" + material.mName, 1);
        addCatalyst(card, "ingot" + material.mName, 1);
        addCatalyst(card, "rawOre" + material.mName, 1);
    }

    // endregion builder wrappers
}
