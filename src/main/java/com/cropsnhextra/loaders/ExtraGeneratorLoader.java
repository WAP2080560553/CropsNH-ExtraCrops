package com.cropsnhextra.loaders;

import java.util.Locale;

import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.generators.MTELargeTurbineFruit;
import com.cropsnhextra.generators.MTEXLTurbineFruit;
import com.cropsnhextra.generators.MTEXLTurbineFruitHP;
import com.cropsnhextra.generators.MTEPlantBatteryGenerator;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;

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
 * The plant battery generator line is split by voltage tier:
 *
 * <ul>
 * <li>LV .. IV: single-block {@link MTEPlantBatteryGenerator} machines. They burn only the battery berry juice and the
 * electric solid of their own voltage tier. Their efficiency drops as the tier rises: 200 % at LV, 160 % at MV, 120 % at
 * HV, 80 % at EV and 40 % at IV. There is no electric solid above IV.</li>
 * <li>HV .. LuV: one XL fruit juice turbine ({@link MTEXLTurbineFruit}), modelled on GregTech's XL steam turbine. It
 * burns the battery berry juice of any tier in the HV .. LuV range.</li>
 * <li>ZPM .. UEV: one XL high pressure fruit juice turbine ({@link MTEXLTurbineFruitHP}), modelled on GregTech's XL
 * high pressure steam turbine. It burns the battery berry juice of any tier in the ZPM .. UEV range and the superheated
 * fruit juice produced by the large supercritical fruit juice turbine.</li>
 * <li>UIV .. MAX: one large supercritical fruit juice turbine ({@link MTELargeTurbineFruit}), modelled on GregTech's
 * large supercritical steam turbine. It burns the battery berry juice of any tier in the UIV .. MAX range and outputs
 * the superheated fruit juice one to one.</li>
 * </ul>
 *
 * <p>
 * Each turbine is a single meta tile entity covering its whole voltage range. The burned juice tier caps the output
 * voltage: every installed dynamo hatch must be at least the turbine's minimum tier and at most the lowest tier among
 * the juices burned in the current tick. A higher tier juice is downward compatible, a lower tier juice only allows its
 * own tier.
 *
 * <p>
 * The turbine multi-block efficiency is the copied GregTech rotor formula with the rotor efficiency raised by 25 %.
 *
 * <p>
 * The single-block generators run on per-tier fuel recipe maps ({@link FuelBackend}), so the GregTech
 * {@code MTEBasicGenerator} fuel lookup works unchanged. Each fuel recipe stores the energy per operation in
 * {@code specialValue}: 20 * V[tier] EU per mB of juice, and 40 * V[tier] EU per electric solid item (the item value is
 * multiplied by 10 by {@code MTEBasicGenerator}, so the recipe value is 4000 * V[tier]).
 *
 * <p>
 * Registration timing: the meta tile entities must be constructed while GregTech's preload flag is set, so
 * {@link #preInit()} runs from the mod's preInit after GregTech's. The fuel recipes are added in {@link #postInit()}
 * after the items and fluids exist.
 */
public final class ExtraGeneratorLoader {

    /** First voltage index of the single-block generators (LV). */
    private static final int FIRST_SINGLE_BLOCK_VOLTAGE_INDEX = VoltageIndex.LV;
    /** Last voltage index of the single-block generators (IV). */
    private static final int LAST_SINGLE_BLOCK_VOLTAGE_INDEX = VoltageIndex.IV;
    /** Efficiency of the LV single-block generator, in percent; drops by 40 points per tier. */
    private static final int LV_EFFICIENCY = 200;

    /** First meta tile entity id used by this addon. */
    private static final int FIRST_META_TILE_ENTITY_ID = 29001;

    private static final int FUEL_MAP_COUNT = LAST_SINGLE_BLOCK_VOLTAGE_INDEX - FIRST_SINGLE_BLOCK_VOLTAGE_INDEX + 1;
    private static final RecipeMap<FuelBackend>[] FUEL_MAPS = new RecipeMap[FUEL_MAP_COUNT];

    private ExtraGeneratorLoader() {}

    public static void preInit() {
        createFuelMaps();
        int id = FIRST_META_TILE_ENTITY_ID;
        for (int voltageIndex = FIRST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex <= LAST_SINGLE_BLOCK_VOLTAGE_INDEX; voltageIndex++) {
            new MTEPlantBatteryGenerator(id++, voltageIndex);
        }
        new MTEXLTurbineFruit(id++);
        new MTEXLTurbineFruitHP(id++);
        new MTELargeTurbineFruit(id++);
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

    /** The fuel recipe map of the single-block generator of {@code voltageIndex} (LV .. IV). */
    public static RecipeMap<FuelBackend> getFuelMap(int voltageIndex) {
        return FUEL_MAPS[voltageIndex - FIRST_SINGLE_BLOCK_VOLTAGE_INDEX];
    }

    /** The efficiency of the single-block generator of {@code voltageIndex} (LV .. IV), in percent. */
    public static int singleBlockEfficiency(int voltageIndex) {
        return LV_EFFICIENCY - 40 * (voltageIndex - FIRST_SINGLE_BLOCK_VOLTAGE_INDEX);
    }

    /** The lower-case voltage tier name used in registry names and lang keys (e.g. {@code lv}, {@code zpm}). */
    public static String tierNameLower(int voltageIndex) {
        return ExtraSoils.tierName(voltageIndex)
            .toLowerCase(Locale.ROOT);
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
