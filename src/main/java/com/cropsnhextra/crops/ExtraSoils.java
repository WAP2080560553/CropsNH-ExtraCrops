package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.registries.SoilRegistry;
import com.gtnewhorizon.cropsnh.farming.registries.SoilTramplingResistanceRegistry;

import gregtech.api.GregTechAPI;
import gregtech.api.enums.MetaTileEntityIDs;

/**
 * Soil lists added by this addon.
 *
 * <p>
 * GregTech's battery buffers (1x1/2x2/3x3/4x4 at every voltage tier) are registered as one soil list per voltage tier,
 * so that crop sticks can be placed on top of them and only the battery berry crop of that tier can be planted there.
 * The lists also remember each buffer meta's size and voltage tier; the battery berry crops read those back when
 * harvested to scale their yield.
 */
public final class ExtraSoils {

    /** Prefix of the per-tier battery buffer soil list registry ids (e.g. {@code batteryBoxLV}). */
    public static final String BATTERY_BOX_SOIL_ID_PREFIX = "batteryBox";

    private static final String BATTERY_BUFFER_PREFIX = "BATTERY_BUFFER_";

    /** Voltage tier names in {@code VoltageIndex} order (0 = ULV .. 14 = MAX). */
    private static final String[] TIER_NAMES = { "ULV", "LV", "MV", "HV", "EV", "IV", "LuV", "ZPM", "UV", "UHV", "UEV",
        "UIV", "UMV", "UXV", "MAX" };

    /** Per-tier battery buffer soil lists, indexed by {@code VoltageIndex}; filled by {@link #init()}. */
    private static final ISoilList[] BATTERY_BOXES = new ISoilList[TIER_NAMES.length];

    /** Buffer size (1..4) keyed by the block meta of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_SIZE = new HashMap<>();
    /** Voltage tier index (0 = ULV .. 14 = MAX) keyed by the block meta of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_TIER = new HashMap<>();

    private ExtraSoils() {}

    public static void init() {
        BUFFER_SIZE.clear();
        BUFFER_TIER.clear();
        for (int i = 0; i < BATTERY_BOXES.length; i++) {
            BATTERY_BOXES[i] = null;
        }

        Block gtMachines = GregTechAPI.sBlockMachines;
        if (gtMachines == null) return;

        Map<Integer, List<BlockWithMeta>> blocksByTier = new HashMap<>();
        for (MetaTileEntityIDs id : MetaTileEntityIDs.values()) {
            if (!id.name()
                .startsWith(BATTERY_BUFFER_PREFIX)) continue;
            int size = parseSize(id.name());
            int tier = parseTier(id.name());
            if (size < 0 || tier < 0) continue;
            blocksByTier.computeIfAbsent(tier, k -> new ArrayList<>())
                .add(new BlockWithMeta(gtMachines, id.ID));
            BUFFER_SIZE.put(id.ID, size);
            BUFFER_TIER.put(id.ID, tier);
        }

        for (Map.Entry<Integer, List<BlockWithMeta>> entry : blocksByTier.entrySet()) {
            int tier = entry.getKey();
            ISoilList soilList = soilForTier(tier);
            BlockWithMeta[] soils = entry.getValue()
                .toArray(new BlockWithMeta[0]);
            soilList.registerBlock(soils);
            // Metal casings should not be trampled.
            for (BlockWithMeta soil : soils) {
                SoilTramplingResistanceRegistry.instance.setResistance(soil, SoilTramplingResistanceRegistry.IMMUNE);
            }
        }
    }

    /**
     * The dedicated battery buffer soil list for {@code voltageIndex} (0 = ULV .. 14 = MAX). Only battery berry crops
     * of this tier accept it, so the crop can only be planted on a battery buffer of the same voltage tier.
     */
    public static ISoilList getBatteryBoxSoil(int voltageIndex) {
        return soilForTier(voltageIndex);
    }

    /** The GregTech voltage tier name (e.g. {@code "LV"}) of {@code voltageIndex} (0 = ULV .. 14 = MAX). */
    public static String tierName(int voltageIndex) {
        if (voltageIndex < 0 || voltageIndex >= TIER_NAMES.length) {
            throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
        return TIER_NAMES[voltageIndex];
    }

    private static ISoilList soilForTier(int voltageIndex) {
        if (voltageIndex < 0 || voltageIndex >= BATTERY_BOXES.length) {
            throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
        ISoilList soilList = BATTERY_BOXES[voltageIndex];
        if (soilList == null) {
            soilList = SoilRegistry.instance.get(BATTERY_BOX_SOIL_ID_PREFIX + TIER_NAMES[voltageIndex]);
            BATTERY_BOXES[voltageIndex] = soilList;
        }
        return soilList;
    }

    /**
     * The side length (1..4) of the battery buffer at {@code meta} of {@code block}, or 0 when the block is not a
     * battery buffer.
     */
    public static int getBufferSize(Block block, int meta) {
        if (block != GregTechAPI.sBlockMachines) return 0;
        Integer size = BUFFER_SIZE.get(meta);
        return size == null ? 0 : size;
    }

    /**
     * The voltage tier index (0 = ULV .. 14 = MAX) of the battery buffer at {@code meta} of {@code block}, or -1 when
     * the block is not a battery buffer.
     */
    public static int getBufferVoltageTier(Block block, int meta) {
        if (block != GregTechAPI.sBlockMachines) return -1;
        Integer tier = BUFFER_TIER.get(meta);
        return tier == null ? -1 : tier;
    }

    private static int parseSize(String enumName) {
        String[] parts = enumName.substring(BATTERY_BUFFER_PREFIX.length())
            .split("_");
        if (parts.length < 4) return -1;
        try {
            int size = Integer.parseInt(parts[0]);
            return size >= 1 && size <= 4 ? size : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static int parseTier(String enumName) {
        String[] parts = enumName.substring(BATTERY_BUFFER_PREFIX.length())
            .split("_");
        if (parts.length < 4) return -1;
        for (int i = 0; i < TIER_NAMES.length; i++) {
            if (TIER_NAMES[i].equals(parts[3])) return i;
        }
        return -1;
    }
}
