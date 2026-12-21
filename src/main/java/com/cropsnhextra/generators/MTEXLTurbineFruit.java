package com.cropsnhextra.generators;

import java.util.ArrayList;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.FluidStack;

import gregtech.GTLoggers;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.items.MetaGeneratedTool;
import gregtech.api.recipe.check.CheckRecipeResult;
import gregtech.api.recipe.check.CheckRecipeResultRegistry;
import gregtech.api.recipe.check.SimpleCheckRecipeResult;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTUtility;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.TurbineStatCalculator;
import gregtech.api.util.shutdown.ShutDownReasonRegistry;
import gregtech.common.tileentities.machines.multi.xlturbines.MTEXLTurbineSteam;
import gtPlusPlus.core.util.math.MathUtils;

/**
 * XL fruit juice turbine (HV to LuV), a copy of GregTech's XL steam turbine that burns the battery berry juice of any
 * voltage tier in the HV .. LuV range.
 *
 * <p>
 * The turbine rotor formula is GregTech's, with the rotor efficiency raised by 25 %. Every mB of juice gives
 * {@code 0.5 * rotor efficiency * 1.25} EU, with the same optimal flow, loose-fit and flow-overflow behaviour as the
 * copied XL steam turbine.
 *
 * <p>
 * It also burns the normal fruit juice ({@code cropsnhextra.normalFruitJuice}) produced one to one by the XL high
 * pressure fruit juice turbine; the normal fruit juice counts as the highest tier (LuV). While running it outputs plain
 * water at 160:1 (one mB of water per 160 mB of juice).
 *
 * <p>
 * The burned juice tier caps the output voltage: every installed dynamo hatch must output at least HV and at most the
 * lowest tier among the juices burned in the current tick. A higher tier juice is downward compatible (a LuV juice can
 * run an HV, EV, IV or LuV dynamo), a lower tier juice only allows its own tier (an HV juice only allows an HV dynamo).
 *
 * <p>
 * Only one kind of juice may be present in the input hatches at a time. When several kinds of juice are present, the
 * turbine does not work and the controller GUI reports {@link FruitTurbineHelper#MULTIPLE_JUICES_FAILURE_KEY}; the
 * turbine has to be restarted with a soft hammer after the extra juice is cleared.
 *
 * <p>
 * {@code MTEXLTurbineBase.fluidIntoPower} is package-private, so the fuel handling cannot be overridden directly. This
 * class overrides the public {@code checkProcessing()} with the copied base logic and computes the power in
 * {@link #fruitFluidIntoPower(ArrayList, TurbineStatCalculator)}.
 */
public class MTEXLTurbineFruit extends MTEXLTurbineSteam {

    /** The rotor efficiency bonus over the copied GregTech XL turbine. */
    protected static final float ROTOR_EFFICIENCY_BONUS = 1.25f;

    /** The lowest voltage tier this turbine burns and outputs (HV). */
    public static final int MIN_VOLTAGE_INDEX = VoltageIndex.HV;
    /** The highest voltage tier this turbine burns and outputs (LuV). */
    public static final int MAX_VOLTAGE_INDEX = VoltageIndex.LuV;

    /** Accumulated water remainder, in mB, for the 160:1 plain water output. */
    private float waterRemainder;

    public MTEXLTurbineFruit(int aID) {
        super(aID, "cropsnhextra.xlturbinefruit", "XL Fruit Juice Turbine");
    }

    public MTEXLTurbineFruit(String aName) {
        super(aName);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
        return new MTEXLTurbineFruit(mName);
    }

    @Override
    public String getLocalNameKey() {
        return "cropsnhextra.generators.xlFruitTurbine.name";
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new MultiblockTooltipBuilder();
        tt.addMachineType(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.machineType"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.xlFruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.3"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.4"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.2"))
            .toolTipFinisher();
        return tt;
    }

    /**
     * Copied from {@code MTEXLTurbineBase.checkProcessing()} with the fuel power replaced by
     * {@link #fruitFluidIntoPower(ArrayList, TurbineStatCalculator)} and the output voltage cap check added.
     */
    @Override
    public CheckRecipeResult checkProcessing() {
        try {
            if (!validateTurbinesForProcessing()) {
                return CheckRecipeResultRegistry.NO_TURBINE_FOUND;
            }
            ArrayList<FluidStack> fluids = getStoredFluids();
            ItemStack turbine = getPrimaryTurbine();
            if (turbine == null) {
                stopMachine(ShutDownReasonRegistry.NO_TURBINE);
                return CheckRecipeResultRegistry.NO_TURBINE_FOUND;
            }
            TurbineStatCalculator stat = new TurbineStatCalculator((MetaGeneratedTool) turbine.getItem(), turbine);
            if (!fluids.isEmpty()) {
                if (FruitTurbineHelper.countJuiceKinds(fluids) > 1) {
                    lEUt = 0;
                    mEfficiency = 0;
                    stopMachine(ShutDownReasonRegistry.NONE);
                    return SimpleCheckRecipeResult.ofFailure(FruitTurbineHelper.MULTIPLE_JUICES_FAILURE_KEY);
                }
                int capTier = FruitTurbineHelper
                    .resolveOutputCapTier(
                        fluids,
                        computeRealOptFlow(stat),
                        MIN_VOLTAGE_INDEX,
                        MAX_VOLTAGE_INDEX,
                        -1,
                        MAX_VOLTAGE_INDEX);
                if (capTier >= 0 && !FruitTurbineHelper
                    .dynamosWithinOutputRange(mDynamoHatches, mExoticDynamoHatches, MIN_VOLTAGE_INDEX, capTier)) {
                    lEUt = 0;
                    mEfficiency = 0;
                    stopMachine(ShutDownReasonRegistry.INSUFFICIENT_DYNAMO);
                    return SimpleCheckRecipeResult.ofFailure(FruitTurbineHelper.DYNAMO_INVALID_FAILURE_KEY);
                }
                if (baseEff == 0 || optFlow == 0 || counter >= 512
                    || getBaseMetaTileEntity().hasWorkJustBeenEnabled()
                    || getBaseMetaTileEntity().hasInventoryBeenModified()) {
                    counter = 0;
                    float baseEffFloat = 0.0f;
                    float optFlowFloat = 0.0f;
                    baseEffFloat += stat.getBaseEfficiency() * 100.0f;
                    optFlowFloat += (float) GTUtility.safeInt(
                        (long) Math.max(Float.MIN_NORMAL, (float) getSpeedMultiplier() * stat.getOptimalFlow()));
                    baseEff = MathUtils.roundToClosestInt((double) baseEffFloat);
                    optFlow = (long) MathUtils.roundToClosestInt((double) optFlowFloat);
                    if (optFlow <= 0 || baseEff <= 0) {
                        stopMachine(ShutDownReasonRegistry.NONE);
                        return CheckRecipeResultRegistry.NO_FUEL_FOUND;
                    }
                } else {
                    counter++;
                }
            }
            long power = fruitFluidIntoPower(fluids, stat);
            long diff = power - lEUt;
            int delta = Math.max(10, GTUtility.safeInt(Math.abs(diff) / 100L));
            if (Math.abs(diff) > delta) {
                lEUt += (long) delta * (diff > 0 ? 1 : -1);
            } else {
                lEUt = power;
            }
            if (lEUt <= 0) {
                lEUt = 0;
                mEfficiency = 0;
                return CheckRecipeResultRegistry.NO_FUEL_FOUND;
            }
            mMaxProgresstime = 1;
            mEfficiencyIncrease = 10;
            return CheckRecipeResultRegistry.GENERATING;
        } catch (Exception e) {
            GTLoggers.GT_FML_LOGGER.error("Error while checking XL fruit turbine fuel", e);
            return CheckRecipeResultRegistry.CRASH;
        }
    }

    /** The optimal flow of the rotor at the current speed multiplier, matching the copied fuel calculation. */
    protected double computeRealOptFlow(TurbineStatCalculator aTurbineStats) {
        return (double) ((float) getSpeedMultiplier()
            * (looseFit ? aTurbineStats.getOptimalLooseSteamFlow() : aTurbineStats.getOptimalSteamFlow()));
    }

    /**
     * The copied XL steam turbine fuel calculation, burning the battery berry juice of any voltage tier in the
     * HV .. LuV range and the normal fruit juice, with the rotor efficiency raised by 25 %. While burning it outputs
     * plain water at 160:1.
     */
    protected long fruitFluidIntoPower(ArrayList<FluidStack> aFluids, TurbineStatCalculator aTurbineStats) {
        if (aFluids.size() == 0) {
            return 0L;
        }
        realOptFlow = computeRealOptFlow(aTurbineStats);
        int optFlowLeft = MathUtils.safeInt((long) (realOptFlow * 1.25d));
        storedFluid = 0;
        int totalFlow = 0;
        for (FluidStack fs : aFluids) {
            if (optFlowLeft <= 0) {
                break;
            }
            if (fs == null || fs.getFluid() == null) {
                continue;
            }
            int tier = FruitTurbineHelper.juiceVoltageIndex(fs.getFluid());
            boolean isNormal = FruitTurbineHelper.isNormalJuice(fs.getFluid());
            if ((tier < MIN_VOLTAGE_INDEX || tier > MAX_VOLTAGE_INDEX) && !isNormal) {
                continue;
            }
            int consumed = Math.min(fs.amount, optFlowLeft);
            if (consumed <= 0) {
                continue;
            }
            depleteInput(new FluidStack(fs.getFluid(), consumed));
            storedFluid += consumed;
            optFlowLeft -= consumed;
            totalFlow += consumed;
        }
        if (totalFlow <= 0) {
            return 0L;
        }
        int waterAmount = accumulateWater(totalFlow / 160.0f);
        if (waterAmount > 0) {
            addOutputPartial(GTModHandler.getWater(waterAmount));
        }
        long power = (long) ((float) totalFlow * 0.5f);
        if ((double) totalFlow != realOptFlow) {
            float effFactor = 1.0f
                - Math.abs((float) totalFlow - (float) realOptFlow) / (float) realOptFlow;
            power = (long) ((float) power * effFactor);
            power = Math.max(
                1,
                MathUtils.safeInt(
                    (long) ((float) power
                        * (looseFit ? aTurbineStats.getLooseSteamEfficiency() : aTurbineStats.getSteamEfficiency())
                        * ROTOR_EFFICIENCY_BONUS)));
        } else {
            power = MathUtils.safeInt(
                (long) ((float) power
                    * (looseFit ? aTurbineStats.getLooseSteamEfficiency() : aTurbineStats.getSteamEfficiency())
                    * ROTOR_EFFICIENCY_BONUS));
        }
        return power;
    }

    /** Accumulates the fractional water remainder and returns the whole mB of water produced this tick. */
    private int accumulateWater(float aAmount) {
        waterRemainder += aAmount;
        int whole = (int) waterRemainder;
        waterRemainder -= whole;
        return whole;
    }
}
