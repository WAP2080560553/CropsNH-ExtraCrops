package com.cropsnhextra.loaders;

import static gregtech.api.recipe.RecipeMaps.fluidExtractionRecipes;

import net.minecraftforge.fluids.FluidStack;

import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.utility.ExtraGasFluids;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;

import bartworks.system.material.WerkstoffLoader;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;

/**
 * GregTech recipes for the gas berries and the two fuel berries.
 *
 * <p>
 * The model is CropsNH's own oil berry, whose only processing recipe is a single fluid extraction line: one berry in,
 * {@code Materials.Oil.getFluid(100)} out, LV, two seconds. The gas berries work the same way, but the numbers are not
 * copyable, because a berry is a solid and a gas is far less dense than oil. Producing 100 mB of gas from a whole berry
 * would make the crop worthless next to the chemical routes, so one berry yields a full bucket and the duration
 * carries the balancing instead.
 *
 * <p>
 * Every recipe is the same shape (one berry, one bucket of gas, LV, a duration), so the table below is the whole
 * balance: the duration is the cost, and the durations are ordered by how hard the gas is to get without a farm.
 *
 * <ul>
 * <li>Oxygen and nitrogen are free: an air centrifuge gives both at ULV, so the berry only has to compete with a
 * machine that runs on nothing. Two seconds.</li>
 * <li>Hydrogen comes out of water electrolysis and needs a chemical reactor and a steady supply of cells. Three
 * seconds.</li>
 * <li>Chlorine needs salt water and an electrolyser, and it comes with sodium as a co-product that has to be dealt
 * with, so the berry is allowed to be the fastest way. Four seconds.</li>
 * <li>Natural gas and benzene are the two fuel gases. Natural gas is drilled or distilled; benzene is a tower product
 * several steps into the oil chain, so it costs more than the raw fuel. Five and eight seconds.</li>
 * <li>Heavy and light fuel are the two refinery cuts, and they are liquids, not gases. Heavy fuel is the bottom cut and
 * the cheapest useful fuel in the pack, but it still has to be desulfurated, so it lands just above natural gas. Light
 * fuel is the higher-grade cut with far more downstream uses, so it costs the most of the four fuels. Seven and ten
 * seconds.</li>
 * <li>Argon, helium and radon are air-separation and nuclear by-products: each needs a plant the player would not build
 * for a single gas. Ten, twelve and sixteen seconds.</li>
 * <li>Neon, krypton and xenon are the same air separation one tier further in, and oganesson is the superheavy
 * synthetic, so they get the longest durations of the set. Eighteen, twenty, twenty-two and thirty seconds.</li>
 * </ul>
 *
 * <p>
 * Only fluid extraction is registered. The base mod's oil line also has density conversion and distillation tower
 * recipes, but those exist because oil has several grades worth converting between; a gas has no grades, and the gases
 * themselves are already the input to the pack's own chemistry, so a player who wants a specific chemical can take the
 * gas and use it there.
 *
 * <p>
 * Timing: this runs from {@code postInit} after {@link com.cropsnhextra.crops.ExtraCropLoader}, so the material leaf
 * variants the recipes use as input are already registered and their stacks are valid. The four noble gases also
 * depend on BartWorks having filled {@code WerkstoffLoader.fluids}, which it does during its own pre-init.
 */
public final class ExtraGTRecipeLoader {

    private ExtraGTRecipeLoader() {}

    public static void postInit() {
        registerGasExtraction();
    }

    /** One berry in, one bucket of gas out, LV. */
    private static void extraction(MaterialLeafVariant berry, FluidStack gas, int seconds) {
        GTValues.RA.stdBuilder()
            .itemInputs(berry.get(1))
            .fluidOutputs(gas)
            .eut(TierEU.RECIPE_LV)
            .duration(seconds * 20)
            .addTo(fluidExtractionRecipes);
    }

    private static void registerGasExtraction() {
        // The three gases of the original release.
        extraction(ExtraMaterialLeafVariants.oxygenBerry, ExtraGasFluids.of(Materials.Oxygen, 1000), 2);
        extraction(ExtraMaterialLeafVariants.hydrogenBerry, ExtraGasFluids.of(Materials.Hydrogen, 1000), 3);
        extraction(ExtraMaterialLeafVariants.chlorineBerry, ExtraGasFluids.of(Materials.Chlorine, 1000), 4);

        // The fuel gases.
        extraction(ExtraMaterialLeafVariants.naturalGasBerry, ExtraGasFluids.of(Materials.NaturalGas, 1000), 5);
        extraction(ExtraMaterialLeafVariants.benzeneBerry, ExtraGasFluids.of(Materials.Benzene, 1000), 8);

        // The simple atmospheric gases.
        extraction(ExtraMaterialLeafVariants.nitrogenBerry, ExtraGasFluids.of(Materials.Nitrogen, 1000), 2);
        extraction(ExtraMaterialLeafVariants.heliumBerry, ExtraGasFluids.of(Materials.Helium, 1000), 12);
        extraction(ExtraMaterialLeafVariants.argonBerry, ExtraGasFluids.of(Materials.Argon, 1000), 10);
        extraction(ExtraMaterialLeafVariants.radonBerry, ExtraGasFluids.of(Materials.Radon, 1000), 16);

        // The four noble gases that only BartWorks defines.
        extraction(ExtraMaterialLeafVariants.neonBerry, ExtraGasFluids.of(WerkstoffLoader.Neon, 1000), 18);
        extraction(ExtraMaterialLeafVariants.kryptonBerry, ExtraGasFluids.of(WerkstoffLoader.Krypton, 1000), 20);
        extraction(ExtraMaterialLeafVariants.xenonBerry, ExtraGasFluids.of(WerkstoffLoader.Xenon, 1000), 22);
        extraction(ExtraMaterialLeafVariants.oganessonBerry, ExtraGasFluids.of(WerkstoffLoader.Oganesson, 1000), 30);

        // The two refinery fuels. They are liquids rather than gases, but they come out of the same tower as the fuel
        // gases above and are handled identically: ExtraGasFluids falls back to getFluid when a material has no gas,
        // which is what makes this work without a second code path.
        extraction(ExtraMaterialLeafVariants.lightFuelBerry, ExtraGasFluids.of(Materials.LightFuel, 1000), 10);
        extraction(ExtraMaterialLeafVariants.heavyFuelBerry, ExtraGasFluids.of(Materials.HeavyFuel, 1000), 7);

        // The eight chemical berries, appended after the fuel berries. Their durations follow the
        // depth of the breeding chain: the further down the chemistry, the longer the extraction.
        extraction(ExtraMaterialLeafVariants.dieselBerry, ExtraGasFluids.of(Materials.Diesel, 1000), 12);
        extraction(ExtraMaterialLeafVariants.nitricAcidBerry, ExtraGasFluids.of(Materials.NitricAcid, 1000), 18);
        extraction(ExtraMaterialLeafVariants.aceticAcidBerry, ExtraGasFluids.of(Materials.AceticAcid, 1000), 14);
        extraction(
            ExtraMaterialLeafVariants.hydricSulfideBerry,
            ExtraGasFluids.of(Materials.HydricSulfide, 1000),
            8);
        extraction(
            ExtraMaterialLeafVariants.sulfuricAcidBerry,
            ExtraGasFluids.of(Materials.SulfuricAcid, 1000),
            20);
        extraction(ExtraMaterialLeafVariants.ethenoneBerry, ExtraGasFluids.of(Materials.Ethenone, 1000), 24);
        extraction(
            ExtraMaterialLeafVariants.tetranitromethaneBerry,
            ExtraGasFluids.of(Materials.Tetranitromethane, 1000),
            28);
        extraction(
            ExtraMaterialLeafVariants.highCetaneDieselBerry,
            ExtraGasFluids.of(Materials.NitroFuel, 1000),
            35);

        // The combustion promoter is the generator additive brewed in the large chemical reactor. Its
        // fluid is not a GregTech material, so it is looked up by registry name.
        extraction(
            ExtraMaterialLeafVariants.combustionPromoterBerry,
            ExtraGasFluids.byName("combustionpromotor", 1000),
            22);
    }
}
