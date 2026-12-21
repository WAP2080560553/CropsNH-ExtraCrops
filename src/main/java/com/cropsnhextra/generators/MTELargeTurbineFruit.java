package com.cropsnhextra.generators;

import java.util.ArrayList;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.FluidStack;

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
import gregtech.common.tileentities.machines.multi.turbines.MTELargeTurbineSCSteam;

/**
 * Large supercritical fruit juice turbine (UIV to MAX), a copy of GregTech's large supercritical steam turbine that
 * burns the battery berry juice of any voltage tier in the UIV .. MAX range and outputs the superheated fruit juice one
 * to one.
 *
 * <p>
 * The turbine rotor formula is GregTech's, with the rotor efficiency raised by 25 %. Every mB of juice gives
 * {@code 1 * rotor efficiency * 1.25} EU and produces one mB of superheated fruit juice, with the same optimal flow,
 * loose-fit and flow-overflow behaviour as the copied large supercritical steam turbine. Steam is voided, just like in
 * the copied turbine.
 *
 * <p>
 * The burned juice tier caps the output voltage: every installed dynamo hatch must output at least UIV and at most the
 * lowest tier among the juices burned in the current tick. A higher tier juice is downward compatible, a lower tier
 * juice only allows its own tier.
 *
 * <p>
 * Only one kind of juice may be present in the input hatches at a time. When several kinds of juice are present, the
 * turbine does not work and the controller GUI reports {@link FruitTurbineHelper#MULTIPLE_JUICES_FAILURE_KEY}; the
 * turbine has to be restarted with a soft hammer after the extra juice is cleared.
 */
public class MTELargeTurbineFruit extends MTELargeTurbineSCSteam {

    /** The rotor efficiency bonus over the copied GregTech large supercritical turbine. */
    private static final float ROTOR_EFFICIENCY_BONUS = 1.25f;

    /** The lowest voltage tier this turbine burns and outputs (UIV). */
    public static final int MIN_VOLTAGE_INDEX = VoltageIndex.UIV;
    /** The highest voltage tier this turbine burns and outputs (MAX). */
    public static final int MAX_VOLTAGE_INDEX = VoltageIndex.MAX;

    public MTELargeTurbineFruit(int aID) {
        super(aID, "cropsnhextra.largeturbinefruit", "Large Supercritical Fruit Juice Turbine");
    }

    public MTELargeTurbineFruit(String aName) {
        super(aName);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
        return new MTELargeTurbineFruit(mName);
    }

    @Override
    public String getLocalNameKey() {
        return "cropsnhextra.generators.largeScFruitTurbine.name";
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new MultiblockTooltipBuilder();
        tt.addMachineType(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.machineType"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.largeScFruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.3"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.4"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.2"))
            .toolTipFinisher();
        return tt;
    }

    /**
     * Copied from {@code MTELargeTurbineBase.checkProcessing()} with the output voltage cap check added.
     */
    @Override
    public CheckRecipeResult checkProcessing() {
        ItemStack stack = getControllerSlot();
        if ((counter & 7) == 0 && (stack == null || !(stack.getItem() instanceof MetaGeneratedTool)
            || stack.getItemDamage() < 170
            || stack.getItemDamage() > 179)) {
            stopMachine(ShutDownReasonRegistry.NO_TURBINE);
            return CheckRecipeResultRegistry.NO_TURBINE_FOUND;
        }
        TurbineStatCalculator stat = new TurbineStatCalculator((MetaGeneratedTool) stack.getItem(), stack);
        ArrayList<FluidStack> fluids = getStoredFluids();
        if (!fluids.isEmpty()) {
            if (FruitTurbineHelper.countJuiceKinds(fluids) > 1) {
                lEUt = 0;
                mEfficiency = 0;
                stopMachine(ShutDownReasonRegistry.NONE);
                return SimpleCheckRecipeResult.ofFailure(FruitTurbineHelper.MULTIPLE_JUICES_FAILURE_KEY);
            }
            if (baseEff == 0 || optFlow == 0 || counter >= 512
                || getBaseMetaTileEntity().hasWorkJustBeenEnabled()
                || getBaseMetaTileEntity().hasInventoryBeenModified()) {
                counter = 0;
                baseEff = useLegacyEfficiencyScaling() ? (int) stat.getBaseEfficiency()
                    : (int) (100.0f * stat.getBaseEfficiency());
                optFlow = (int) stat.getOptimalFlow();
                overflowMultiplier = stat.getOverflowEfficiency();
                if (optFlow <= 0 || baseEff <= 0) {
                    stopMachine(ShutDownReasonRegistry.NONE);
                    return CheckRecipeResultRegistry.NO_FUEL_FOUND;
                }
            } else {
                counter++;
            }
            double realOptFlow = (double) (looseFit ? stat.getOptimalLooseSteamFlow() : stat.getOptimalSteamFlow());
            int capTier = FruitTurbineHelper
                .resolveOutputCapTier(fluids, realOptFlow, MIN_VOLTAGE_INDEX, MAX_VOLTAGE_INDEX, -1, -1);
            if (capTier >= 0 && !FruitTurbineHelper
                .dynamosWithinOutputRange(mDynamoHatches, mExoticDynamoHatches, MIN_VOLTAGE_INDEX, capTier)) {
                lEUt = 0;
                mEfficiency = 0;
                stopMachine(ShutDownReasonRegistry.INSUFFICIENT_DYNAMO);
                return SimpleCheckRecipeResult.ofFailure(FruitTurbineHelper.DYNAMO_INVALID_FAILURE_KEY);
            }
        }
        int power = fluidIntoPower(fluids, stat);
        int diff = GTUtility.safeInt((long) power - lEUt);
        int delta = Math.max(10, GTUtility.safeInt(Math.abs((long) diff) / 100L));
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
    }

    /**
     * The copied large supercritical steam turbine fuel calculation, burning the battery berry juice of any voltage tier
     * in the UIV .. MAX range, with the rotor efficiency raised by 25 %. One mB of juice produces one mB of superheated
     * fruit juice.
     */
    @Override
    public int fluidIntoPower(ArrayList<FluidStack> aFluids, TurbineStatCalculator aTurbineStats) {
        realOptFlow = (double) (looseFit ? aTurbineStats.getOptimalLooseSteamFlow()
            : aTurbineStats.getOptimalSteamFlow());
        int optFlowLeft = GTUtility.safeInt((long) (realOptFlow * 1.25d));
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
            if (tier >= MIN_VOLTAGE_INDEX && tier <= MAX_VOLTAGE_INDEX) {
                int consumed = Math.min(fs.amount, optFlowLeft);
                if (consumed <= 0) {
                    continue;
                }
                depleteInput(new FluidStack(fs.getFluid(), consumed));
                storedFluid += fs.amount;
                optFlowLeft -= consumed;
                totalFlow += consumed;
            } else if (GTModHandler.isAnySteam(fs)) {
                depleteInput(new FluidStack(fs.getFluid(), fs.amount));
            }
        }
        if (totalFlow <= 0) {
            return 0;
        }
        int power = totalFlow;
        addOutputPartial(com.cropsnhextra.utility.ExtraBatteryBerryFluids.getSuperheatedJuiceStack(totalFlow));
        float efficiency = looseFit ? aTurbineStats.getLooseSteamEfficiency() : aTurbineStats.getSteamEfficiency();
        if ((double) totalFlow == realOptFlow) {
            power = GTUtility.safeInt((long) ((float) power * efficiency * ROTOR_EFFICIENCY_BONUS));
        } else {
            float effFactor = 1.0f
                - Math.abs((float) totalFlow - (float) realOptFlow) / (float) realOptFlow;
            power = Math.max(
                1,
                GTUtility.safeInt(
                    (long) (1.0f * (float) power * effFactor * efficiency * ROTOR_EFFICIENCY_BONUS)));
        }
        if ((long) power > maxPower) {
            power = GTUtility.safeInt(maxPower);
        }
        return power;
    }
}
