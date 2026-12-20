package com.cropsnhextra.loaders;

import java.util.Locale;

import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.generators.MTEPlantBatteryGenerator;
import com.cropsnhextra.generators.MTEPlantBatteryGeneratorMultiblock;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;

import gregtech.api.casing.Casings;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBuilder;
import gregtech.api.recipe.maps.FuelBackend;
import gregtech.api.util.GTRecipeConstants;

/**
 * Registers the plant battery generators and their fuel recipes.
 *
 * <p>
 * Every voltage tier from LV to MAX has a generator that burns only the battery berry products of its own tier: the
 * battery berry juice (fluid) and the electric solid (item). The low tiers (LV .. UV) are single-block generators that
 * reuse GregTech's combustion generator logic; the high tiers (UHV .. MAX) are multiblock generators, because there is
 * no single-block generator of that size in the pack.
 *
 * <p>
 * The single-block generators run on per-tier fuel recipe maps ({@link FuelBackend}), so the GregTech
 * {@code MTEBasicGenerator} fuel lookup works unchanged. Each fuel recipe stores the energy per operation in
 * {@code specialValue}: 20 * V[tier] EU per mB of juice, and 40 * V[tier] EU per electric solid item (the item value is
 * multiplied by 10 by {@code MTEBasicGenerator}, so the recipe value is 4000 * V[tier]).
 *
 * <p>
 * The multiblock generators do not use a recipe map: their fuel values exceed what a {@code specialValue} int can hold
 * at those tiers, so they compute the long energy values directly in {@code checkProcessing()}.
 *
 * <p>
 * Registration timing: the meta tile entities must be constructed while GregTech's preload flag is set, so
 * {@link #preInit()} runs from the mod's preInit after GregTech's. The fuel recipes are added in {@link #postInit()}
 * after the items and fluids exist.
 */
public final class ExtraGeneratorLoader {

    /** First voltage index of the single-block generators (LV). */
    private static final int FIRST_SINGLE_BLOCK_VOLTAGE_INDEX = VoltageIndex.LV;
    /** Last voltage index of the single-block generators (UV). */
    private static final int LAST_SINGLE_BLOCK_VOLTAGE_INDEX = VoltageIndex.UV;
    /** First voltage index of the multiblock generators (UHV). */
    private static final int FIRST_MULTIBLOCK_VOLTAGE_INDEX = VoltageIndex.UHV;
    /** Last voltage index of the multiblock generators (MAX). */
    private static final int LAST_MULTIBLOCK_VOLTAGE_INDEX = VoltageIndex.MAX;

    /** First meta tile entity id used by this addon. 29001 .. 29008 single-block, 29009 .. 29014 multiblock. */
    private static final int FIRST_META_TILE_ENTITY_ID = 29001;

    private static final int FUEL_MAP_COUNT = LAST_SINGLE_BLOCK_VOLTAGE_INDEX - FIRST_SINGLE_BLOCK_VOLTAGE_INDEX + 1;
    private static final RecipeMap<FuelBackend>[] FUEL_MAPS = new RecipeMap[FUEL_MAP_COUNT];

    private ExtraGeneratorLoader() {}

    public static void preInit() {
        createFuelMaps();
        registerSingleBlockGenerators();
        registerMultiblockGenerators();
    }

    public static void postInit() {
        registerFuelRecipes();
    }

    @SuppressWarnings("unchecked")
    private static void createFuelMaps() {
        for (int i = 0; i < FUEL_MAP_COUNT; i++) {
            int voltageIndex = FIRST_SINGLE_BLOCK_VOLTAGE_INDEX + i;
            String name = "cropsnhextra.recipe.plantbatterygenerator." + tierNameLower(voltageIndex);
            FUEL_MAPS[i] = RecipeMapBuilder.<FuelBackend>of(name, FuelBackend::new)
                .maxIO(1, 0, 1, 1)
                .build();
        }
    }

    /** The fuel recipe map of the single-block generator of {@code voltageIndex} (LV .. UV). */
    public static RecipeMap<FuelBackend> getFuelMap(int voltageIndex) {
        return FUEL_MAPS[voltageIndex - FIRST_SINGLE_BLOCK_VOLTAGE_INDEX];
    }

    /** The machine casing of the multiblock generator of {@code voltageIndex} (UHV .. MAX). */
    public static Casings getCasing(int voltageIndex) {
        switch (voltageIndex) {
            case VoltageIndex.UHV:
                return Casings.UHVMachineCasing;
            case VoltageIndex.UEV:
                return Casings.UEVMachineCasing;
            case VoltageIndex.UIV:
                return Casings.UIVMachineCasing;
            case VoltageIndex.UMV:
                return Casings.UMVMachineCasing;
            case VoltageIndex.UXV:
                return Casings.UXVMachineCasing;
            case VoltageIndex.MAX:
                return Casings.MAXMachineCasing;
            default:
                throw new IllegalArgumentException(
                    "No plant battery generator casing for voltage index " + voltageIndex);
        }
    }

    /** The lower-case voltage tier name used in registry names and lang keys (e.g. {@code lv}, {@code zpm}). */
    public static String tierNameLower(int voltageIndex) {
        return ExtraSoils.tierName(voltageIndex)
            .toLowerCase(Locale.ROOT);
    }

    private static void registerSingleBlockGenerators() {
        int id = FIRST_META_TILE_ENTITY_ID;
        for (int voltageIndex = FIRST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex <= LAST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex++) {
            new MTEPlantBatteryGenerator(id++, voltageIndex);
        }
    }

    private static void registerMultiblockGenerators() {
        int id = FIRST_META_TILE_ENTITY_ID + FUEL_MAP_COUNT;
        for (int voltageIndex = FIRST_MULTIBLOCK_VOLTAGE_INDEX; voltageIndex <= LAST_MULTIBLOCK_VOLTAGE_INDEX; voltageIndex++) {
            new MTEPlantBatteryGeneratorMultiblock(id++, voltageIndex);
        }
    }

    private static void registerFuelRecipes() {
        for (int voltageIndex = FIRST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex <= LAST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex++) {
            long voltage = GTValues.V[voltageIndex];
            // 1 mB of juice gives 20 * V[tier] EU.
            int juiceValue = (int) (20L * voltage);
            // MTEBasicGenerator multiplies item fuel values by 10 * efficiency (100), so 40 * V[tier] gives
            // 40,000 * V[tier] EU per electric solid item.
            int solidValue = (int) (40L * voltage);
            RecipeMap<FuelBackend> map = getFuelMap(voltageIndex);
            GTValues.RA.stdBuilder()
                .fluidInputs(ExtraBatteryBerryFluids.getFluidStack(voltageIndex, 1))
                .duration(0)
                .eut(0)
                .specialValue(juiceValue)
                .metadata(GTRecipeConstants.FUEL_VALUE, juiceValue)
                .addTo(map);
            GTValues.RA.stdBuilder()
                .itemInputs(ExtraItems.getElectricSolidStack(voltageIndex, 1))
                .duration(0)
                .eut(0)
                .specialValue(solidValue)
                .metadata(GTRecipeConstants.FUEL_VALUE, solidValue)
                .addTo(map);
        }
    }
}
