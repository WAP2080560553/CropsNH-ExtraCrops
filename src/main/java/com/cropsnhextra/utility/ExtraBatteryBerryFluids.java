package com.cropsnhextra.utility;

import java.util.Locale;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseBatteryBerry;
import com.cropsnhextra.reference.ExtraReference;

/**
 * The battery berry juices: one fluid per voltage tier from LV to MAX, coloured with the tier's voltage colour. A
 * battery berry extracts into 1000 mB of its tier's fluid.
 *
 * <p>
 * There is also a single superheated fruit juice fluid ({@code cropsnhextra.superheatedFruitJuice}), produced by the
 * large supercritical fruit juice turbine from its own voltage tier's juice and burned by the XL high pressure fruit
 * juice turbine.
 *
 * <p>
 * The XL high pressure fruit juice turbine also produces a single normal fruit juice fluid
 * ({@code cropsnhextra.normalFruitJuice}) one to one, which is burned by the XL fruit juice turbine (HV .. LuV).
 */
public final class ExtraBatteryBerryFluids {

    /** First voltage index with a battery berry juice (LV). */
    private static final int FIRST_VOLTAGE_INDEX = 1;
    /** Number of voltage tiers with a battery berry juice (LV .. MAX). */
    private static final int TIER_COUNT = 14;

    /** Registry name of the single superheated fruit juice fluid. */
    public static final String SUPERHEATED_JUICE_NAME = ExtraReference.MOD_ID + ".superheatedFruitJuice";
    /** Colour of the superheated fruit juice (orange red). */
    private static final int SUPERHEATED_JUICE_COLOR = 0xFF4500;
    /** Registry name of the single normal fruit juice fluid. */
    public static final String NORMAL_JUICE_NAME = ExtraReference.MOD_ID + ".normalFruitJuice";
    /** Colour of the normal fruit juice (amber). */
    private static final int NORMAL_JUICE_COLOR = 0xFFC107;

    private static final Fluid[] FLUIDS = new Fluid[TIER_COUNT];
    private static Fluid superheatedJuice;
    private static Fluid normalJuice;

    private ExtraBatteryBerryFluids() {}

    public static void preInit() {
        for (int i = 0; i < TIER_COUNT; i++) {
            int voltageIndex = FIRST_VOLTAGE_INDEX + i;
            String name = ExtraReference.MOD_ID + ".batteryBerryJuice." + tierNameLower(voltageIndex);
            FLUIDS[i] = new BatteryBerryFluid(name, ExtraCropBaseBatteryBerry.tierColor(voltageIndex));
        }
        superheatedJuice = new BatteryBerryFluid(SUPERHEATED_JUICE_NAME, SUPERHEATED_JUICE_COLOR);
        normalJuice = new BatteryBerryFluid(NORMAL_JUICE_NAME, NORMAL_JUICE_COLOR);
    }

    /** The battery berry juice fluid of {@code voltageIndex} (LV .. MAX). */
    public static Fluid getFluid(int voltageIndex) {
        return FLUIDS[voltageIndex - FIRST_VOLTAGE_INDEX];
    }

    /** A stack of {@code amount} mB of the battery berry juice of {@code voltageIndex} (LV .. MAX). */
    public static FluidStack getFluidStack(int voltageIndex, int amount) {
        return new FluidStack(getFluid(voltageIndex), amount);
    }

    /** The single superheated fruit juice fluid. */
    public static Fluid getSuperheatedJuice() {
        return superheatedJuice;
    }

    /** A stack of {@code amount} mB of the superheated fruit juice. */
    public static FluidStack getSuperheatedJuiceStack(int amount) {
        return new FluidStack(superheatedJuice, amount);
    }

    /** The single normal fruit juice fluid produced by the XL high pressure fruit juice turbine. */
    public static Fluid getNormalJuice() {
        return normalJuice;
    }

    /** A stack of {@code amount} mB of the normal fruit juice. */
    public static FluidStack getNormalJuiceStack(int amount) {
        return new FluidStack(normalJuice, amount);
    }

    /** The lower-case voltage tier name used in registry names and lang keys (e.g. {@code lv}, {@code zpm}). */
    public static String tierNameLower(int voltageIndex) {
        return ExtraSoils.tierName(voltageIndex)
            .toLowerCase(Locale.ROOT);
    }
}
