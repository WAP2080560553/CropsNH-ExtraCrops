package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import gregtech.api.GregTechAPI;
import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

/**
 * GregTech battery buffer lookups used by the battery berry crops.
 *
 * <p>
 * GregTech stores a machine's identity in its tile entity, not in the block meta (every machine is
 * {@code sBlockMachines} with meta 0), so a battery buffer can only be identified through the tile entity. The
 * per-tier battery buffer ids are collected once in {@link #init()}; the battery berry crops check them through
 * {@link #hasBatteryBoxBelow(World, int, int, int, int)} and read the buffer's size and voltage tier back when
 * harvested to scale their yield.
 */
public final class ExtraSoils {

    private static final String BATTERY_BUFFER_PREFIX = "BATTERY_BUFFER_";

    /** Voltage tier names in {@code VoltageIndex} order (0 = ULV .. 14 = MAX). */
    private static final String[] TIER_NAMES = { "ULV", "LV", "MV", "HV", "EV", "IV", "LuV", "ZPM", "UV", "UHV", "UEV",
        "UIV", "UMV", "UXV", "MAX" };

    /** Buffer size (1..4) keyed by the MetaTileEntity id of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_SIZE = new HashMap<>();
    /** Voltage tier index (0 = ULV .. 14 = MAX) keyed by the MetaTileEntity id of the battery buffer. */
    private static final Map<Integer, Integer> BUFFER_TIER = new HashMap<>();

    private ExtraSoils() {}

    public static void init() {
        BUFFER_SIZE.clear();
        BUFFER_TIER.clear();

        for (MetaTileEntityIDs id : MetaTileEntityIDs.values()) {
            if (!id.name()
                .startsWith(BATTERY_BUFFER_PREFIX)) continue;
            int size = parseSize(id.name());
            int tier = parseTier(id.name());
            if (size < 0 || tier < 0) continue;
            BUFFER_SIZE.put(id.ID, size);
            BUFFER_TIER.put(id.ID, tier);
        }
    }

    /** The GregTech voltage tier name (e.g. {@code "LV"}) of {@code voltageIndex} (0 = ULV .. 14 = MAX). */
    public static String tierName(int voltageIndex) {
        if (voltageIndex < 0 || voltageIndex >= TIER_NAMES.length) {
            throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
        return TIER_NAMES[voltageIndex];
    }

    /**
     * The side length (1..4) of the battery buffer with the given MetaTileEntity id, or 0 when the id is not a battery
     * buffer.
     */
    public static int getBufferSize(int metaTileID) {
        Integer size = BUFFER_SIZE.get(metaTileID);
        return size == null ? 0 : size;
    }

    /**
     * The voltage tier index (0 = ULV .. 14 = MAX) of the battery buffer with the given MetaTileEntity id, or -1 when
     * the id is not a battery buffer.
     */
    public static int getBufferVoltageTier(int metaTileID) {
        Integer tier = BUFFER_TIER.get(metaTileID);
        return tier == null ? -1 : tier;
    }

    /**
     * The MetaTileEntity id of the battery buffer at the given position, or -1 when the block there is not a GregTech
     * machine or not a battery buffer.
     */
    public static int getBatteryBufferID(World world, int x, int y, int z) {
        if (world == null) return -1;
        TileEntity te = world.getTileEntity(x, y, z);
        if (!(te instanceof IGregTechTileEntity)) return -1;
        int id = ((IGregTechTileEntity) te).getMetaTileID();
        return BUFFER_TIER.containsKey(id) ? id : -1;
    }

    /**
     * True when the block directly below the soil under the crop stick (i.e. two blocks below the crop stick) is a
     * battery buffer of {@code voltageIndex} (0 = ULV .. 14 = MAX).
     */
    public static boolean hasBatteryBoxBelow(World world, int x, int y, int z, int voltageIndex) {
        int id = getBatteryBufferID(world, x, y - 2, z);
        return id >= 0 && getBufferVoltageTier(id) == voltageIndex;
    }

    /** The battery buffers (1x1..4x4) of {@code voltageIndex} as ItemStacks, for NEI. */
    public static List<ItemStack> getBatteryBufferItems(int voltageIndex) {
        List<ItemStack> stacks = new ArrayList<>();
        if (GregTechAPI.sBlockMachines == null) return stacks;
        List<Integer> ids = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : BUFFER_TIER.entrySet()) {
            if (entry.getValue() == voltageIndex) ids.add(entry.getKey());
        }
        ids.sort(Comparator.comparingInt(ExtraSoils::getBufferSize));
        for (int id : ids) {
            stacks.add(new ItemStack(GregTechAPI.sBlockMachines, 1, id));
        }
        return stacks;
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
