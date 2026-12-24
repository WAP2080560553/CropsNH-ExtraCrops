package com.cropsnhextra.loaders;

import static gregtech.api.recipe.RecipeMaps.centrifugeRecipes;
import static gregtech.api.recipe.RecipeMaps.fluidExtractionRecipes;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import com.cropsnhextra.crops.ExtraCrops;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseBatteryBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.cropsnhextra.utility.ExtraGasFluids;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

import bartworks.system.material.WerkstoffLoader;
import goodgenerator.items.GGMaterial;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.util.GTModHandler;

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
        registerLeafCentrifuging();
        registerBatteryBerryProcessing();
        registerLargeBlackLotusRecipes();
    }

    /**
     * One large black lotus breaks down into two Botania black lotuses. Skipped when Botania is not installed, since
     * the output item cannot be resolved.
     */
    private static void registerLargeBlackLotusRecipes() {
        if (ExtraCrops.LargeBlackLotus == null) return;
        ItemStack blackLotus = ExtraCropUtils.modItem("Botania", "blackLotus", 2, 0);
        if (blackLotus == null) {
            LogHelper.debug("Skipping the large black lotus breakdown recipe: Botania black lotus not found");
            return;
        }
        GTModHandler.addShapelessCraftingRecipe(blackLotus, new Object[] { ExtraItems.getLargeBlackLotusStack(1) });
    }

    /**
     * One material leaf in the centrifuge yields nine dust of the same material.
     *
     * <p>
     * The solid crops harvest into leaves instead of dust, so this is the only way to turn a harvest into the
     * material. LV with a 20 second duration puts the processing at the same tier as the seed generator and the
     * fluid extraction line, so a player who can breed the crop can also process it. A material without a dust form
     * is skipped with a warning: its leaves still drop, but there is nothing to centrifuge them into.
     */
    private static void registerLeafCentrifuging() {
        centrifugeLeaf(ExtraMaterialLeafVariants.chromeLeaf, Materials.Chrome);
        centrifugeLeaf(ExtraMaterialLeafVariants.magnesiumLeaf, Materials.Magnesium);
        centrifugeLeaf(ExtraMaterialLeafVariants.grossularLeaf, Materials.Grossular);
        centrifugeLeaf(ExtraMaterialLeafVariants.amethystLeaf, Materials.Amethyst);
        centrifugeLeaf(ExtraMaterialLeafVariants.topazLeaf, Materials.Topaz);
        centrifugeLeaf(ExtraMaterialLeafVariants.opalLeaf, Materials.Opal);
        centrifugeLeaf(ExtraMaterialLeafVariants.jadeLeaf, Materials.Jade);
        centrifugeLeaf(ExtraMaterialLeafVariants.amberLeaf, Materials.Amber);
        centrifugeLeaf(ExtraMaterialLeafVariants.blueTopazLeaf, Materials.BlueTopaz);
        centrifugeLeaf(ExtraMaterialLeafVariants.boraxLeaf, Materials.Borax);
        centrifugeLeaf(ExtraMaterialLeafVariants.cryoliteLeaf, Materials.Cryolite);
        centrifugeLeaf(ExtraMaterialLeafVariants.spodumeneLeaf, Materials.Spodumene);
        centrifugeLeaf(ExtraMaterialLeafVariants.lepidoliteLeaf, Materials.Lepidolite);
        centrifugeLeaf(ExtraMaterialLeafVariants.zeoliteLeaf, Materials.Zeolite);
        centrifugeLeaf(ExtraMaterialLeafVariants.talcLeaf, Materials.Talc);
        centrifugeLeaf(ExtraMaterialLeafVariants.certusQuartzLeaf, Materials.CertusQuartz);
        centrifugeLeaf(ExtraMaterialLeafVariants.firestoneLeaf, Materials.Firestone);
        centrifugeLeaf(ExtraMaterialLeafVariants.fluixLeaf, Materials.Fluix);
        centrifugeLeaf(ExtraMaterialLeafVariants.darkSteelLeaf, Materials.DarkSteel);
        centrifugeLeaf(ExtraMaterialLeafVariants.stainlessSteelLeaf, Materials.StainlessSteel);
        centrifugeLeaf(ExtraMaterialLeafVariants.pyrotheumLeaf, Materials.Pyrotheum);
        centrifugeLeaf(ExtraMaterialLeafVariants.cryotheumLeaf, Materials.Cryotheum);
        centrifugeLeaf(ExtraMaterialLeafVariants.energeticAlloyLeaf, Materials.EnergeticAlloy);
        centrifugeLeaf(ExtraMaterialLeafVariants.vibrantAlloyLeaf, Materials.VibrantAlloy);
        centrifugeLeaf(ExtraMaterialLeafVariants.neodymiumLeaf, Materials.Neodymium);
        centrifugeLeaf(ExtraMaterialLeafVariants.uraniumLeaf, Materials.Uranium);
        centrifugeLeaf(ExtraMaterialLeafVariants.plutoniumLeaf, Materials.Plutonium);
        centrifugeLeaf(ExtraMaterialLeafVariants.thoriumLeaf, Materials.Thorium);
        centrifugeLeaf(ExtraMaterialLeafVariants.indiumLeaf, Materials.Indium);
        centrifugeLeaf(ExtraMaterialLeafVariants.sunnariumLeaf, Materials.Sunnarium);
        centrifugeLeaf(ExtraMaterialLeafVariants.enderiumLeaf, Materials.Enderium);
        centrifugeLeaf(ExtraMaterialLeafVariants.bedrockiumLeaf, Materials.Bedrockium);
        centrifugeLeaf(ExtraMaterialLeafVariants.naquadahLeaf, Materials.Naquadah);
        centrifugeLeaf(ExtraMaterialLeafVariants.quantiumLeaf, Materials.Quantium);
        centrifugeLeaf(ExtraMaterialLeafVariants.rareEarthLeaf, Materials.RareEarth);
        centrifugeLeaf(ExtraMaterialLeafVariants.europiumLeaf, Materials.Europium);
        centrifugeLeaf(ExtraMaterialLeafVariants.triniumLeaf, Materials.Trinium);
        centrifugeLeaf(ExtraMaterialLeafVariants.oriharukonLeaf, Materials.Oriharukon);
        centrifugeLeaf(ExtraMaterialLeafVariants.lutetiumLeaf, Materials.Lutetium);
        centrifugeLeaf(ExtraMaterialLeafVariants.americiumLeaf, Materials.Americium);
        centrifugeLeaf(ExtraMaterialLeafVariants.naquadriaLeaf, Materials.Naquadria);
        centrifugeLeaf(ExtraMaterialLeafVariants.neutroniumLeaf, Materials.Neutronium);
        centrifugeLeaf(ExtraMaterialLeafVariants.cosmicNeutroniumLeaf, Materials.CosmicNeutronium);
        centrifugeLeaf(ExtraMaterialLeafVariants.kevlarLeaf, Materials.Kevlar);
        centrifugeLeaf(ExtraMaterialLeafVariants.infinityCatalystLeaf, Materials.InfinityCatalyst);
        centrifugeLeaf(ExtraMaterialLeafVariants.infinityLeaf, Materials.Infinity);
    }

    /** One leaf in, nine dust out, LV, twenty seconds. */
    private static void centrifugeLeaf(MaterialLeafVariant leaf, Materials material) {
        ItemStack dust = ExtraCropUtils.dust(material, 9);
        if (dust == null) {
            LogHelper.warn(
                "No dust form for " + material.mName + "; skipping the centrifuge recipe for " + leaf.getUnlocalizedName());
            return;
        }
        GTValues.RA.stdBuilder()
            .itemInputs(leaf.get(1))
            .itemOutputs(dust)
            .eut(TierEU.RECIPE_LV)
            .duration(20 * 20)
            .addTo(centrifugeRecipes);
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

        // The nine chemical berries, appended after the fuel berries. Their durations follow the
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
        // The high octane gasoline berry, the EV step above the high cetane diesel berry.
        extraction(
            ExtraMaterialLeafVariants.highOctaneGasolineBerry,
            ExtraGasFluids.of(Materials.GasolinePremium, 1000),
            40);

        // The combustion promoter is the generator additive brewed in the large chemical reactor. Its
        // fluid is not a GregTech material, so it is looked up by registry name.
        extraction(
            ExtraMaterialLeafVariants.combustionPromoterBerry,
            ExtraGasFluids.byName("combustionpromotor", 1000),
            22);

        // The honey berry extracts into Forestry's honey fluid. It is a bee product rather than a GregTech
        // material, so the fluid is looked up by registry name; six seconds puts it just above the two refinery
        // fuels, which is where a farmed LV product belongs.
        extraction(ExtraMaterialLeafVariants.honeyBerry, ExtraGasFluids.byName("for.honey", 1000), 6);

        // The fluorine berry. Fluorine is the HV member of the halogen line and is made by electrolysing
        // hydrofluoric acid, so it is given a duration above the other reactive gases: 24 seconds.
        extraction(ExtraMaterialLeafVariants.fluorineBerry, ExtraGasFluids.of(Materials.Fluorine, 1000), 24);

        // The dragon blood berry. Dragon blood is the endgame potion fluid brewed from dragon blood shards; it has no
        // GregTech material, so it is looked up by its potion fluid registry name. Forty seconds puts it above every
        // other berry, matching its UEV tier.
        extraction(ExtraMaterialLeafVariants.dragonBloodBerry, ExtraGasFluids.byName("potion.dragonblood", 1000), 40);

        // The naquadah fuel berries (0.3.0). One berry extracts into 1000 mB of the matching GoodGenerator
        // naquadah-based fuel. The durations follow the burn time each grade gets in the Naquadah Fuel Engine
        // (GoodGenerator.cfg: 60/70/80/100/160/240 ticks), so the higher grades stay proportionally more
        // valuable per berry as the fuels themselves do.
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkI,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkI, 1000),
            60);
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkII,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkII, 1000),
            70);
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkIII,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkIII, 1000),
            80);
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkIV,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkIV, 1000),
            100);
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkV,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkV, 1000),
            160);
        extraction(
            ExtraMaterialLeafVariants.naquadahFuelBerryMkVI,
            ExtraGasFluids.of(GGMaterial.naquadahBasedFuelMkVI, 1000),
            240);
    }

    /**
     * The battery berries (0.0.21): one juice fluid and one solid electricity item per voltage tier (LV .. MAX).
     *
     * <p>
     * A battery berry extracts into 1000 mB of its tier's juice, and from LV to IV two berries centrifuge into one solid
     * electricity item (there is no electric solid above IV). The recipes run at the voltage of the crop's own tier, so
     * the LV recipes (30 EU/t) can also be run in the steam centrifuge and the other steam multi-block machines; higher
     * tiers need a machine of that voltage tier.
     */
    private static void registerBatteryBerryProcessing() {
        for (int voltageIndex = VoltageIndex.LV; voltageIndex <= VoltageIndex.MAX; voltageIndex++) {
            MaterialLeafVariant berry = ExtraCropBaseBatteryBerry.berryForTier(voltageIndex);
            long eut = recipeEutForTier(voltageIndex);
            GTValues.RA.stdBuilder()
                .itemInputs(berry.get(1))
                .fluidOutputs(ExtraBatteryBerryFluids.getFluidStack(voltageIndex, 1000))
                .eut(eut)
                .duration(20 * 20)
                .addTo(fluidExtractionRecipes);
            if (voltageIndex <= VoltageIndex.IV) {
                GTValues.RA.stdBuilder()
                    .itemInputs(berry.get(2))
                    .itemOutputs(ExtraItems.getElectricSolidStack(voltageIndex, 1))
                    .eut(eut)
                    .duration(20 * 20)
                    .addTo(centrifugeRecipes);
            }
        }
    }

    /** The GregTech recipe voltage of the battery berry recipes for {@code voltageIndex} (LV .. MAX). */
    private static long recipeEutForTier(int voltageIndex) {
        switch (voltageIndex) {
            case VoltageIndex.LV:
                return TierEU.RECIPE_LV;
            case VoltageIndex.MV:
                return TierEU.RECIPE_MV;
            case VoltageIndex.HV:
                return TierEU.RECIPE_HV;
            case VoltageIndex.EV:
                return TierEU.RECIPE_EV;
            case VoltageIndex.IV:
                return TierEU.RECIPE_IV;
            case VoltageIndex.LuV:
                return TierEU.RECIPE_LuV;
            case VoltageIndex.ZPM:
                return TierEU.RECIPE_ZPM;
            case VoltageIndex.UV:
                return TierEU.RECIPE_UV;
            case VoltageIndex.UHV:
                return TierEU.RECIPE_UHV;
            case VoltageIndex.UEV:
                return TierEU.RECIPE_UEV;
            case VoltageIndex.UIV:
                return TierEU.RECIPE_UIV;
            case VoltageIndex.UMV:
                return TierEU.RECIPE_UMV;
            case VoltageIndex.UXV:
                return TierEU.RECIPE_UXV;
            case VoltageIndex.MAX:
                return TierEU.RECIPE_MAX;
            default:
                throw new IllegalArgumentException("No battery berry recipe tier for voltage index " + voltageIndex);
        }
    }
}
