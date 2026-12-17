package com.cropsnhextra.farming.requirements;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;


import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IMachineBreedingRequirement;
import com.gtnewhorizon.cropsnh.api.IWorldBreedingRequirement;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

/**
 * Restricts a mutation to a cyclic range of vanilla moon phases.
 *
 * <p>
 * The phase numbers are vanilla's {@code World#getMoonPhase()}: 0 full moon, 1 waning gibbous, 2 waning half (last
 * quarter), 3 waning crescent, 4 new moon, 5 waxing crescent, 6 waxing half (first quarter), 7 waxing gibbous. The range
 * is inclusive and wraps around, so {@code (6, 2)} means waxing half, waxing gibbous, full moon, waning gibbous and
 * waning half.
 *
 * <p>
 * Used for the MagicBees moon-phase rules: Vis can only be bred around the half moons, and Arcane, Supernatural and
 * Empowering get a bonus (a second mutation with the same parents and output that only matches in their favourable
 * phase) the way the corresponding bees do.
 */
public class MoonPhaseBreedingRequirement implements IWorldBreedingRequirement, IMachineBreedingRequirement {

    private static final String[] PHASE_KEYS = { "cropsnhextra_moonPhase.full", "cropsnhextra_moonPhase.waningGibbous",
        "cropsnhextra_moonPhase.waningHalf", "cropsnhextra_moonPhase.waningCrescent", "cropsnhextra_moonPhase.new",
        "cropsnhextra_moonPhase.waxingCrescent", "cropsnhextra_moonPhase.waxingHalf",
        "cropsnhextra_moonPhase.waxingGibbous" };

    private final int from;
    private final int to;

    public MoonPhaseBreedingRequirement(int from, int to) {
        this.from = from;
        this.to = to;
    }

    public int getFrom() {
        return this.from;
    }

    public int getTo() {
        return this.to;
    }

    /** Inclusive cyclic check; {@code from <= to} is a plain range, otherwise the range wraps past 7 to 0. */
    public static boolean isBetween(int phase, int from, int to) {
        if (from <= to) return phase >= from && phase <= to;
        return phase >= from || phase <= to;
    }

    public boolean matches(World world) {
        return world != null && isBetween(world.getMoonPhase(), this.from, this.to);
    }

    @Override
    public boolean canBreed(ArrayList<ICropCard> parents, World world, ICropStickTile tile, int x, int y, int z) {
        return this.matches(world);
    }

    @Override
    public boolean canBreed(ArrayList<ICropCard> parents, IGregTechTileEntity te, ItemStack[] catalysts,
        int[] consumptionTracker) {
        return te != null && this.matches(te.getWorld());
    }

    @Override
    public List<ItemStack> getMachineOnlyCatalystsForNEI() {
        return null;
    }

    @Override
    public String getDescription() {
        return this.getDescriptionForMutationDump();
    }

    @Override
    public String getDescriptionForMutationDump() {
        return StatCollector.translateToLocalFormatted(
            "cropsnhextra_breedingReq.moonPhase",
            StatCollector.translateToLocal(PHASE_KEYS[this.from]),
            StatCollector.translateToLocal(PHASE_KEYS[this.to]));
    }
}
