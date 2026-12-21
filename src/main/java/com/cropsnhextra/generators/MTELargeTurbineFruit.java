package com.cropsnhextra.generators;

import java.util.ArrayList;
import java.util.Locale;

import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

import com.cropsnhextra.loaders.ExtraGeneratorLoader;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;

import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTUtility;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.TurbineStatCalculator;
import gregtech.common.tileentities.machines.multi.turbines.MTELargeTurbineSCSteam;

/**
 * Large supercritical fruit juice turbine (UIV to MAX), a copy of GregTech's large supercritical steam turbine that
 * burns only the battery berry juice of its own voltage tier and outputs the superheated fruit juice one to one.
 *
 * <p>
 * The turbine rotor formula is GregTech's, with the rotor efficiency raised by 25 %. Every mB of juice gives
 * {@code 1 * rotor efficiency * 1.25} EU and produces one mB of superheated fruit juice, with the same optimal flow,
 * loose-fit and flow-overflow behaviour as the copied large supercritical steam turbine. Steam is voided, just like in
 * the copied turbine.
 */
public class MTELargeTurbineFruit extends MTELargeTurbineSCSteam {

    /** The rotor efficiency bonus over the copied GregTech large supercritical turbine. */
    private static final float ROTOR_EFFICIENCY_BONUS = 1.25f;

    private final int voltageIndex;

    public MTELargeTurbineFruit(int aID, int aVoltageIndex) {
        super(
            aID,
            "cropsnhextra.largeturbinefruit." + ExtraGeneratorLoader.tierNameLower(aVoltageIndex),
            ExtraGeneratorLoader.tierNameLower(aVoltageIndex)
                .toUpperCase(Locale.ROOT) + " Large Supercritical Fruit Juice Turbine");
        this.voltageIndex = aVoltageIndex;
    }

    public MTELargeTurbineFruit(String aName) {
        super(aName);
        this.voltageIndex = ExtraGeneratorLoader.voltageIndexForTierName(aName);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
        return new MTELargeTurbineFruit(mName);
    }

    @Override
    public String getLocalNameKey() {
        return "cropsnhextra.generators.largeScFruitTurbine." + ExtraGeneratorLoader.tierNameLower(voltageIndex)
            + ".name";
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new MultiblockTooltipBuilder();
        tt.addMachineType(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.machineType"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.largeScFruitTurbine.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.fruitTurbine.tooltip.2"))
            .toolTipFinisher();
        return tt;
    }

    /**
     * The copied large supercritical steam turbine fuel calculation, restricted to the battery berry juice of this
     * turbine's voltage tier, with the rotor efficiency raised by 25 %. One mB of juice produces one mB of superheated
     * fruit juice.
     */
    @Override
    public int fluidIntoPower(ArrayList<FluidStack> aFluids, TurbineStatCalculator aTurbineStats) {
        realOptFlow = (double) (looseFit ? aTurbineStats.getOptimalLooseSteamFlow()
            : aTurbineStats.getOptimalSteamFlow());
        int optFlowLeft = GTUtility.safeInt((long) (realOptFlow * 1.25d));
        storedFluid = 0;
        int totalFlow = 0;
        Fluid juice = ExtraBatteryBerryFluids.getFluid(voltageIndex);
        for (FluidStack fs : aFluids) {
            if (optFlowLeft <= 0) {
                break;
            }
            if (fs == null || fs.getFluid() == null) {
                continue;
            }
            if (juice.getName()
                .equals(fs.getFluid()
                    .getName())) {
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
        addOutputPartial(ExtraBatteryBerryFluids.getSuperheatedJuiceStack(totalFlow));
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
