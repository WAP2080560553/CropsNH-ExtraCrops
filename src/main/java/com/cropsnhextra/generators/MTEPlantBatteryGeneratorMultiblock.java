package com.cropsnhextra.generators;

import java.util.List;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.common.util.ForgeDirection;

import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.loaders.ExtraGeneratorLoader;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;
import com.gtnewhorizon.structurelib.alignment.constructable.ISurvivalConstructable;
import com.gtnewhorizon.structurelib.structure.IStructureDefinition;
import com.gtnewhorizon.structurelib.structure.ISurvivalBuildEnvironment;
import com.gtnewhorizon.structurelib.structure.StructureDefinition;
import com.gtnewhorizon.structurelib.structure.StructureUtility;

import gregtech.api.casing.Casings;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.HatchElement;
import gregtech.api.enums.Textures.BlockIcons;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.interfaces.ITexture;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.ICasingTextureProvider;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.implementations.MTEExtendedPowerMultiBlockBase;
import gregtech.api.metatileentity.implementations.MTEHatchInputBus;
import gregtech.api.recipe.check.CheckRecipeResult;
import gregtech.api.recipe.check.CheckRecipeResultRegistry;
import gregtech.api.structure.error.StructureError;
import gregtech.api.util.GTStructureUtility;
import gregtech.api.util.MultiblockTooltipBuilder;

/**
 * Multiblock plant battery generator (UHV to MAX).
 *
 * <p>
 * Above UV there is no single-block generator in the pack, so the plant battery generator becomes a 3x3x3 multiblock
 * built from the machine casing of its own voltage tier. It burns only the battery berry products of its own tier:
 * 1 mB of that tier's juice, or one electric solid item of that tier.
 *
 * <p>
 * The energy values are computed as {@code long} directly instead of through a fuel recipe map, because the values
 * exceed the {@code int} range of {@code GTRecipe.mSpecialValue} at these tiers. A juice mB burns for 20 ticks at
 * {@code lEUt = V[tier]}, i.e. 20 * V[tier] EU per mB; one electric solid burns for 40,000 ticks at the same rate, i.e.
 * 40,000 * V[tier] EU per item. That is the same energy as the single-block generator of the same tier, so a tier's
 * multiblock is a straight upgrade of its single-block (it accepts the same fuel at the same conversion rate, with more
 * throughput from its hatches).
 *
 * <p>
 * Structure: a 3x3x3 cube of the tier casing with the controller at the front center and one air block in the middle.
 * It needs a maintenance hatch, a muffler hatch, at least one dynamo hatch and at least one input hatch or input bus.
 */
public class MTEPlantBatteryGeneratorMultiblock
    extends MTEExtendedPowerMultiBlockBase<MTEPlantBatteryGeneratorMultiblock>
    implements ISurvivalConstructable, ICasingTextureProvider {

    /** Number of ticks one mB of juice burns for. */
    private static final int TICKS_PER_MB = 20;
    /** Number of ticks one electric solid item burns for. */
    private static final int TICKS_PER_SOLID = 40_000;
    /** Minimum number of casing blocks required by the structure check. */
    private static final int MIN_CASING = 10;

    private final int voltageIndex;
    private int mCasing;
    private IStructureDefinition<MTEPlantBatteryGeneratorMultiblock> structureDefinition;

    public MTEPlantBatteryGeneratorMultiblock(int aID, int aVoltageIndex) {
        super(
            aID,
            "cropsnhextra.plantbatterygeneratormultiblock." + ExtraGeneratorLoader.tierNameLower(aVoltageIndex),
            ExtraSoils.tierName(aVoltageIndex) + " Plant Battery Generator");
        this.voltageIndex = aVoltageIndex;
    }

    public MTEPlantBatteryGeneratorMultiblock(String aName) {
        super(aName);
        this.voltageIndex = parseVoltageIndex(aName);
    }

    private static int parseVoltageIndex(String aName) {
        String suffix = aName.substring(aName.lastIndexOf('.') + 1);
        for (int voltageIndex = VoltageIndex.UHV; voltageIndex <= VoltageIndex.MAX; voltageIndex++) {
            if (ExtraGeneratorLoader.tierNameLower(voltageIndex)
                .equals(suffix)) return voltageIndex;
        }
        throw new IllegalArgumentException("Unknown plant battery generator multiblock tier in name: " + aName);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity aTileEntity) {
        return new MTEPlantBatteryGeneratorMultiblock(mName);
    }

    @Override
    public ITexture[] getTexture(IGregTechTileEntity aBaseMetaTileEntity, ForgeDirection side, ForgeDirection facing,
        int aColorIndex, boolean aActive, boolean aRedstone) {
        return BlockIcons.createTextureWithCasing(
            this,
            side,
            facing,
            aActive,
            BlockIcons.OVERLAY_FRONT_DIESEL_ENGINE,
            BlockIcons.OVERLAY_FRONT_DIESEL_ENGINE_GLOW,
            BlockIcons.OVERLAY_FRONT_DIESEL_ENGINE_ACTIVE,
            BlockIcons.OVERLAY_FRONT_DIESEL_ENGINE_ACTIVE_GLOW);
    }

    @Override
    public ITexture getCasingTexture() {
        return ExtraGeneratorLoader.getCasing(voltageIndex).getCasingTexture();
    }

    @Override
    public String getLocalNameKey() {
        return "cropsnhextra.generators.plantBatteryGeneratorMultiblock."
            + ExtraGeneratorLoader.tierNameLower(voltageIndex)
            + ".name";
    }

    @Override
    public IStructureDefinition<MTEPlantBatteryGeneratorMultiblock> getStructureDefinition() {
        if (structureDefinition == null) {
            Casings casing = ExtraGeneratorLoader.getCasing(voltageIndex);
            structureDefinition = StructureDefinition.<MTEPlantBatteryGeneratorMultiblock>builder()
                .addShape(
                    mName,
                    StructureUtility.transpose(
                        new String[][] { { "CCC", "CCC", "CCC" }, { "C~C", "C-C", "CCC" },
                            { "CCC", "CCC", "CCC" } }))
                .addElement(
                    'C',
                    GTStructureUtility.buildHatchAdder(MTEPlantBatteryGeneratorMultiblock.class)
                        .atLeast(
                            HatchElement.InputHatch,
                            HatchElement.InputBus,
                            HatchElement.Maintenance,
                            HatchElement.Muffler,
                            HatchElement.Dynamo)
                        .casingIndex(casing.textureId)
                        .hint(1)
                        .buildAndChain(StructureUtility.onElementPass(x -> x.mCasing++, casing.asElement())))
                .build();
        }
        return structureDefinition;
    }

    @Override
    public void checkMachine(IGregTechTileEntity aBaseMetaTileEntity, ItemStack aStack, List<StructureError> errors) {
        mCasing = 0;
        if (!checkPiece(mName, 1, 1, 0, errors)) return;
        checkCasingMin(errors, mCasing, MIN_CASING);
        checkHasAnyInput(errors);
        checkHasMaintenanceHatch(errors);
        checkHasMufflerHatch(errors);
        checkHasDynamoHatch(errors);
    }

    @Override
    public int survivalConstruct(ItemStack stackSize, int elementBudget, ISurvivalBuildEnvironment env) {
        if (mMachine) return -1;
        return survivalBuildPiece(mName, stackSize, 1, 1, 0, elementBudget, env, false, true);
    }

    @Override
    public void construct(ItemStack stackSize, boolean hintsOnly) {
        buildPiece(mName, stackSize, hintsOnly, 1, 1, 0);
    }

    @Override
    public CheckRecipeResult checkProcessing() {
        long voltage = GTValues.V[voltageIndex];
        // 1 mB of this tier's juice: 20 ticks at V[tier] EU/t.
        if (depleteInput(ExtraBatteryBerryFluids.getFluidStack(voltageIndex, 1))) {
            return startBurn(voltage, TICKS_PER_MB);
        }
        // One electric solid of this tier: 40,000 ticks at V[tier] EU/t.
        if (consumeElectricSolid()) {
            return startBurn(voltage, TICKS_PER_SOLID);
        }
        lEUt = 0;
        mEfficiency = 0;
        return CheckRecipeResultRegistry.NO_FUEL_FOUND;
    }

    private CheckRecipeResult startBurn(long voltage, int ticks) {
        lEUt = voltage;
        mMaxProgresstime = ticks;
        mEfficiency = Math.max(0, 10000 - (getIdealStatus() - getRepairStatus()) * 1000);
        mEfficiencyIncrease = 0;
        return CheckRecipeResultRegistry.GENERATING;
    }

    private boolean consumeElectricSolid() {
        Item solid = ExtraItems.getElectricSolid(voltageIndex);
        for (MTEHatchInputBus bus : mInputBusses) {
            if (bus == null) continue;
            for (int slot = 0; slot < bus.getSizeInventory(); slot++) {
                ItemStack stack = bus.getStackInSlot(slot);
                if (stack != null && stack.getItem() == solid) {
                    bus.decrStackSize(slot, 1);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new MultiblockTooltipBuilder();
        tt.addMachineType("Plant Battery Generator")
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.plantBatteryGeneratorMultiblock.tooltip.1"))
            .addInfo(StatCollector.translateToLocal("cropsnhextra.generators.plantBatteryGeneratorMultiblock.tooltip.2"))
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(3, 3, 3, true)
            .addController("Front center")
            .addCasingInfoMin(ExtraGeneratorLoader.getCasing(voltageIndex).getLocalizedName(), MIN_CASING, false)
            .addInputAny("Any input (juice or solid)", "any casing", 1)
            .addDynamoHatch("1+", "any casing", 1)
            .addMaintenanceHatch("1", "any casing", 1)
            .addMufflerHatch("1", "any casing", 1)
            .addAir("1 (center)")
            .toolTipFinisher();
        return tt;
    }
}
