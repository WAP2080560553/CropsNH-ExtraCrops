package com.cropsnhextra.loaders;

import static gregtech.api.recipe.RecipeMaps.fluidExtractionRecipes;

import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;

/**
 * GregTech recipes for the gas berries.
 *
 * <p>
 * The model is CropsNH's own oil berry, whose only processing recipe is a single fluid extraction line: one berry in,
 * {@code Materials.Oil.getFluid(100)} out, LV, two seconds. The gas berries work the same way, but the numbers are not
 * copyable, because a berry is a solid and a gas is far less dense than oil. Producing 100 mB of gas from a whole berry
 * would make the crop worthless next to the chemical routes, so one berry yields a full bucket and the duration
 * carries the balancing instead.
 *
 * <p>
 * The three durations are ordered by how hard the gas is to get without a farm, not by the crop:
 *
 * <ul>
 * <li>Oxygen is the cheapest gas in the pack. Centrifuging air or water gives it at ULV, so the berry only has to
 * compete with a machine that runs on nothing: two seconds.</li>
 * <li>Hydrogen comes out of water electrolysis, which needs a chemical reactor and a steady supply of cells, so it is
 * worth slightly more: three seconds.</li>
 * <li>Chlorine is the awkward one. It needs salt water and an electrolyser, and it comes with sodium as a co-product
 * that has to be dealt with, so the berry is allowed to be the fastest way: four seconds.</li>
 * </ul>
 *
 * <p>
 * Only fluid extraction is registered. The base mod's oil line also has density conversion and distillation tower
 * recipes, but those exist because oil has several grades worth converting between; a gas has no grades, and the
 * gases themselves are already the input to the pack's own chemistry, so a player who wants a specific chemical can
 * take the gas and use it there.
 *
 * <p>
 * Timing: this runs from {@code postInit} after {@link com.cropsnhextra.crops.ExtraCropLoader}, so the material leaf
 * variants the recipes use as input are already registered and their stacks are valid.
 */
public final class ExtraGTRecipeLoader {

    private ExtraGTRecipeLoader() {}

    public static void postInit() {
        registerGasExtraction();
    }

    private static void registerGasExtraction() {
        // Oxygen berry -> oxygen gas.
        GTValues.RA.stdBuilder()
            .itemInputs(ExtraMaterialLeafVariants.oxygenBerry.get(1))
            .fluidOutputs(Materials.Oxygen.getGas(1000))
            .eut(TierEU.RECIPE_LV)
            .duration(2 * 20)
            .addTo(fluidExtractionRecipes);

        // Hydrogen berry -> hydrogen gas.
        GTValues.RA.stdBuilder()
            .itemInputs(ExtraMaterialLeafVariants.hydrogenBerry.get(1))
            .fluidOutputs(Materials.Hydrogen.getGas(1000))
            .eut(TierEU.RECIPE_LV)
            .duration(3 * 20)
            .addTo(fluidExtractionRecipes);

        // Chlorine berry -> chlorine gas.
        GTValues.RA.stdBuilder()
            .itemInputs(ExtraMaterialLeafVariants.chlorineBerry.get(1))
            .fluidOutputs(Materials.Chlorine.getGas(1000))
            .eut(TierEU.RECIPE_LV)
            .duration(4 * 20)
            .addTo(fluidExtractionRecipes);
    }
}
