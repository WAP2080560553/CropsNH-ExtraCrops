package com.cropsnhextra.generators;

import java.util.ArrayList;
import java.util.List;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

import com.cropsnhextra.utility.ExtraBatteryBerryFluids;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.metatileentity.implementations.MTEHatch;
import gregtech.api.metatileentity.implementations.MTEHatchDynamo;
import gregtech.api.util.GTUtility;

/**
 * Shared helpers for the fruit juice turbines: juice tier detection, the input-tier output voltage cap and the dynamo
 * hatch validation.
 *
 * <p>
 * A fruit juice turbine covers a range of voltage tiers. It burns the battery berry juice of any tier in its range, and
 * the tier of the juice being burned caps the output voltage: every dynamo hatch must be at least the turbine's minimum
 * tier and at most the lowest tier among the juices actually burned in the current tick. A higher tier juice is downward
 * compatible, a lower tier juice only allows its own tier.
 */
final class FruitTurbineHelper {

    /** Failure key shown when the installed dynamo hatches exceed the output voltage allowed by the input juice. */
    static final String DYNAMO_INVALID_FAILURE_KEY = "fruit_turbine_dynamo_invalid";

    private FruitTurbineHelper() {}

    /** The voltage index of the battery berry juice {@code aFluid}, or -1 if it is not a battery berry juice. */
    static int juiceVoltageIndex(Fluid aFluid) {
        if (aFluid == null) {
            return -1;
        }
        for (int voltageIndex = VoltageIndex.LV; voltageIndex <= VoltageIndex.MAX; voltageIndex++) {
            Fluid juice = ExtraBatteryBerryFluids.getFluid(voltageIndex);
            if (juice != null && juice.getName()
                .equals(aFluid.getName())) {
                return voltageIndex;
            }
        }
        return -1;
    }

    /** Whether {@code aFluid} is the superheated fruit juice. */
    static boolean isSuperheatedJuice(Fluid aFluid) {
        Fluid superheated = ExtraBatteryBerryFluids.getSuperheatedJuice();
        return aFluid != null && superheated != null && superheated.getName()
            .equals(aFluid.getName());
    }

    /**
     * Simulates which fluids the turbine would burn at {@code aRealOptFlow} (same consumption order and amount as the
     * fuel calculation) and returns the lowest voltage tier among the burned fruit juices, or -1 if no fruit juice would
     * be burned. The superheated fruit juice counts as {@code aSuperheatedTier} when it is non-negative.
     */
    static int resolveOutputCapTier(ArrayList<FluidStack> aFluids, double aRealOptFlow, int aMinVoltageIndex,
        int aMaxVoltageIndex, int aSuperheatedTier) {
        int optFlowLeft = GTUtility.safeInt((long) (aRealOptFlow * 1.25d));
        int capTier = -1;
        for (FluidStack fs : aFluids) {
            if (optFlowLeft <= 0) {
                break;
            }
            if (fs == null || fs.getFluid() == null) {
                continue;
            }
            int tier = juiceVoltageIndex(fs.getFluid());
            if (tier < 0 && aSuperheatedTier >= 0 && isSuperheatedJuice(fs.getFluid())) {
                tier = aSuperheatedTier;
            }
            if (tier < aMinVoltageIndex || tier > aMaxVoltageIndex) {
                continue;
            }
            int consumed = Math.min(fs.amount, optFlowLeft);
            if (consumed <= 0) {
                continue;
            }
            optFlowLeft -= consumed;
            capTier = capTier < 0 ? tier : Math.min(capTier, tier);
        }
        return capTier;
    }

    /**
     * Whether every installed dynamo hatch outputs a voltage between the turbine's minimum tier and the output cap tier
     * (inclusive). An empty dynamo list passes: the machine then simply produces no power.
     */
    static boolean dynamosWithinOutputRange(List<MTEHatchDynamo> aDynamoHatches, List<MTEHatch> aExoticDynamoHatches,
        int aMinVoltageIndex, int aCapTier) {
        long minVoltage = GTValues.V[aMinVoltageIndex];
        long maxVoltage = GTValues.V[aCapTier];
        for (MTEHatchDynamo dynamo : GTUtility.validMTEList(aDynamoHatches)) {
            long voltage = dynamo.maxEUOutput();
            if (voltage < minVoltage || voltage > maxVoltage) {
                return false;
            }
        }
        for (MTEHatch dynamo : GTUtility.validMTEList(aExoticDynamoHatches)) {
            long voltage = dynamo.maxEUOutput();
            if (voltage < minVoltage || voltage > maxVoltage) {
                return false;
            }
        }
        return true;
    }
}
