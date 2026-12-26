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
import gregtech.api.enums.ItemList;
import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

/**
 * GregTech circuit assembler lookups used by the circuit board crops.
 *
 * <p>
 * Below UMV a circuit board crop requires a circuit assembler directly below its sand (two blocks below the crop
 * stick). The assembler's voltage tier is the highest board tier that can be planted above it: an LV assembler accepts
 * ULV and LV boards, an MV assembler accepts ULV, LV and MV boards, and so on. From UMV upward there is no single-block
 * circuit assembler, so those crops require a Nanochip Assembly Complex controller instead.
 */
public final class ExtraCircuitAssemblers {

    private static final String CIRCUIT_ASSEMBLER_PREFIX = "CIRCUIT_ASSEMBLER_";

    /** Board tiers from this tier upward use the Nanochip Assembly Complex controller instead of a circuit assembler. */
    public static final int NANOCHIP_MIN_TIER = VoltageIndex.UMV;

    /** Circuit assembler voltage tier index (1 = LV .. 11 = UIV) keyed by its MetaTileEntity id. */
    private static final Map<Integer, Integer> ASSEMBLER_TIER = new HashMap<>();

    private ExtraCircuitAssemblers() {}

    public static void init() {
        ASSEMBLER_TIER.clear();
        for (MetaTileEntityIDs id : MetaTileEntityIDs.values()) {
            if (!id.name()
                .startsWith(CIRCUIT_ASSEMBLER_PREFIX)) continue;
            int tier = parseTier(id.name());
            if (tier < 0 || tier >= NANOCHIP_MIN_TIER) continue;
            ASSEMBLER_TIER.put(id.ID, tier);
        }
    }

    /**
     * The lowest circuit assembler tier that can grow a crop for {@code boardTier}. There is no ULV circuit assembler,
     * so ULV boards need at least an LV assembler.
     */
    public static int getMinAssemblerTier(int boardTier) {
        return Math.max(VoltageIndex.LV, boardTier);
    }

    /**
     * The voltage tier index of the circuit assembler with the given MetaTileEntity id, or -1 when the id is not a
     * circuit assembler.
     */
    public static int getCircuitAssemblerTier(int metaTileID) {
        Integer tier = ASSEMBLER_TIER.get(metaTileID);
        return tier == null ? -1 : tier;
    }

    /**
     * The voltage tier index of the circuit assembler two blocks below {@code (x, y, z)} (i.e. directly below the sand
     * under a crop stick), or -1 when there is no circuit assembler there.
     */
    public static int getCircuitAssemblerTierBelow(World world, int x, int y, int z) {
        if (world == null) return -1;
        TileEntity te = world.getTileEntity(x, y - 2, z);
        if (!(te instanceof IGregTechTileEntity)) return -1;
        int id = ((IGregTechTileEntity) te).getMetaTileID();
        return getCircuitAssemblerTier(id);
    }

    /**
     * True when the circuit assembler directly below the sand can grow a circuit board crop of {@code boardTier}.
     */
    public static boolean hasCircuitAssemblerBelow(World world, int x, int y, int z, int boardTier) {
        int assemblerTier = getCircuitAssemblerTierBelow(world, x, y, z);
        return assemblerTier >= 0 && assemblerTier >= getMinAssemblerTier(boardTier);
    }

    public static boolean usesNanochipAssemblyComplex(int boardTier) {
        return boardTier >= NANOCHIP_MIN_TIER;
    }

    /**
     * True when the Nanochip Assembly Complex controller sits directly below the sand (two blocks below the crop
     * stick).
     */
    public static boolean hasNanochipAssemblyComplexBelow(World world, int x, int y, int z) {
        if (world == null) return false;
        TileEntity te = world.getTileEntity(x, y - 2, z);
        if (!(te instanceof IGregTechTileEntity)) return false;
        return ((IGregTechTileEntity) te).getMetaTileID() == MetaTileEntityIDs.NANOCHIP_ASSEMBLY_CONTROLLER.ID;
    }

    /** The Nanochip Assembly Complex controller as an ItemStack, for NEI. */
    public static List<ItemStack> getNanochipAssemblyComplexItems() {
        List<ItemStack> stacks = new ArrayList<>();
        ItemStack stack = ItemList.Machine_Multi_NanochipAssemblyComplex.get(1);
        if (stack != null) stacks.add(stack);
        return stacks;
    }

    /** The circuit assemblers of at least {@code minTier} as ItemStacks, for NEI. */
    public static List<ItemStack> getCircuitAssemblerItems(int minTier) {
        List<ItemStack> stacks = new ArrayList<>();
        if (GregTechAPI.sBlockMachines == null) return stacks;
        List<Integer> ids = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : ASSEMBLER_TIER.entrySet()) {
            if (entry.getValue() >= minTier) ids.add(entry.getKey());
        }
        ids.sort(Comparator.comparingInt(ExtraCircuitAssemblers::getCircuitAssemblerTier));
        for (int id : ids) {
            stacks.add(new ItemStack(GregTechAPI.sBlockMachines, 1, id));
        }
        return stacks;
    }

    private static int parseTier(String enumName) {
        String suffix = enumName.substring(CIRCUIT_ASSEMBLER_PREFIX.length());
        for (int i = VoltageIndex.ULV; i <= VoltageIndex.MAX; i++) {
            if (ExtraSoils.tierName(i)
                .equals(suffix)) {
                return i;
            }
        }
        return -1;
    }
}
