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
 */
public final class ExtraBatteryBerryFluids {

    /** First voltage index with a battery berry juice (LV). */
    private static final int FIRST_VOLTAGE_INDEX = 1;
    /** Number of voltage tiers with a battery berry juice (LV .. MAX). */
    private static final int TIER_COUNT = 14;

    private static final Fluid[] FLUIDS = new Fluid[TIER_COUNT];

    private ExtraBatteryBerryFluids() {}

    public static void preInit() {
        for (int i = 0; i < TIER_COUNT; i++) {
            int voltageIndex = FIRST_VOLTAGE_INDEX + i;
            String name = ExtraReference.MOD_ID + ".batteryBerryJuice." + tierNameLower(voltageIndex);
            FLUIDS[i] = new BatteryBerryFluid(name, ExtraCropBaseBatteryBerry.tierColor(voltageIndex));
        }
    }

    /** The battery berry juice fluid of {@code voltageIndex} (LV .. MAX). */
    public static Fluid getFluid(int voltageIndex) {
        return FLUIDS[voltageIndex - FIRST_VOLTAGE_INDEX];
    }

    /** A stack of {@code amount} mB of the battery berry juice of {@code voltageIndex} (LV .. MAX). */
    public static FluidStack getFluidStack(int voltageIndex, int amount) {
        return new FluidStack(getFluid(voltageIndex), amount);
    }

    /** The lower-case voltage tier name used in registry names and lang keys (e.g. {@code lv}, {@code zpm}). */
    public static String tierNameLower(int voltageIndex) {
        return ExtraSoils.tierName(voltageIndex)
            .toLowerCase(Locale.ROOT);
    }
}
