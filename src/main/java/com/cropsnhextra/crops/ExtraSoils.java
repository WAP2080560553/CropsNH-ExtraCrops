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
 * GregTech's battery buffers (1x1/2x2/3x3/4x4 at every voltage tier) are registered as a soil list of their own, so
 * that crop sticks can be placed on top of them and the battery berry crops (and nothing else) can be planted there.
 * The list also remembers each buffer meta's size and voltage tier; the battery berry crops read those back when
 * harvested to scale their yield.
 */
public final class ExtraSoils {

    /** Registry id of the dedicated battery buffer soil list. */
    public static final String BATTERY_BOX_SOIL_ID = "batteryBox";

    private static final String BATTERY_BUFFER_PREFIX = "BATTERY_BUFFER_";

    /** Voltage tier names in {@code VoltageIndex} order (0 = ULV .. 14 = MAX). */
    private static final String[] TIER_NAMES = { "ULV", "LV", "MV", "HV", "EV", "IV", "LuV", "ZPM", "UV", "UHV", "UEV",
        "UIV", "UMV", "UXV", "MAX" };

    /** Dedicated soil list holding every GT battery buffer; set by {@link #init()}. */
    public static ISoilList batteryBox;

    /** Buffer size (1..4) keyed by the block meta of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_SIZE = new HashMap<>();
    /** Voltage tier index (0 = ULV .. 14 = MAX) keyed by the block meta of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_TIER = new HashMap<>();

    private ExtraSoils() {}

    public static void init() {
        batteryBox = SoilRegistry.instance.get(BATTERY_BOX_SOIL_ID);
        BUFFER_SIZE.clear();
        BUFFER_TIER.clear();

        Block gtMachines = GregTechAPI.sBlockMachines;
        if (gtMachines == null) return;

        List<BlockWithMeta> blocks = new ArrayList<>();
        for (MetaTileEntityIDs id : MetaTileEntityIDs.values()) {
            if (!id.name()
                .startsWith(BATTERY_BUFFER_PREFIX)) continue;
            int size = parseSize(id.name());
            int tier = parseTier(id.name());
            if (size < 0 || tier < 0) continue;
            blocks.add(new BlockWithMeta(gtMachines, id.ID));
            BUFFER_SIZE.put(id.ID, size);
            BUFFER_TIER.put(id.ID, tier);
        }

        if (blocks.isEmpty()) return;

        BlockWithMeta[] soils = blocks.toArray(new BlockWithMeta[0]);
        batteryBox.registerBlock(soils);
        // Metal casings should not be trampled.
        for (BlockWithMeta soil : soils) {
            SoilTramplingResistanceRegistry.instance.setResistance(soil, SoilTramplingResistanceRegistry.IMMUNE);
        }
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
