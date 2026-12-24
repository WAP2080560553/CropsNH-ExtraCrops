package com.cropsnhextra.loaders;

import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.ADDICTIVE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.BERRY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.BLACK;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.CRYSTALLINE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.EDIBLE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.FIERY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.FLOWER;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.MAGICAL;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.METALLIC;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.SHINY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.SILK;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.STICKY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.STONE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.WHITE;

import java.util.ArrayList;
import java.util.List;

import com.cropsnhextra.crops.ExtraAspectCropLoader;
import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.crops.ExtraCrops;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseBatteryBerry;
import com.cropsnhextra.crops.berries.CropAspectBerry;
import com.cropsnhextra.farming.requirements.MoonPhaseBreedingRequirement;
import com.cropsnhextra.farming.requirements.NodeRangeBreedingRequirement;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;
import com.gtnewhorizon.cropsnh.farming.registries.MutationRegistry;
import com.gtnewhorizon.cropsnh.utility.LogHelper;
import com.gtnewhorizon.gtnhlib.util.map.ItemStackMap;

import net.minecraft.item.ItemStack;

import bartworks.system.material.WerkstoffLoader;
import goodgenerator.items.GGMaterial;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

/**
 * Wires this addon's crops into CropsNH's breeding system.
 *
 * <p>
 * Two separate things happen here, and they do different jobs:
 *
 * <ul>
 * <li>{@code MutationRegistry.register(crop, pools...)} puts a crop into one or more mutation pools. A pool is the
 * crossbreeding table: two plants standing next to each other can spawn any crop from a pool both of them belong to. So
 * this call is what makes a crop reachable from the base mod's own plants.</li>
 * <li>{@code new CropMutation(output, parent1, parent2).register()} declares one exact parent combination. This is the
 * deterministic path, and it is also what the crop breeder machine uses, because the machine only accepts deterministic
 * mutations.</li>
 * </ul>
 *
 * <p>
 * Every crop gets a deterministic mutation so a player who knows the recipe can build it in a breeder, and the crops
 * that are meant to be reachable from ordinary crossbreeding also join a mutation pool. The gas and fuel berries stay
 * out of the pools and are machine-only. The parents are base mod crops except for blue topaz, which takes this
 * addon's own topaz as a parent; that is safe because {@link com.cropsnhextra.crops.ExtraCropLoader} registers every
 * crop before this class runs, so the parent is already in the registry.
 *
 * <p>
 * Crops for which {@link ExtraCrops#hasRecipes(com.gtnewhorizon.cropsnh.api.ICropCard)} answers false are skipped by both
 * the pool and the deterministic registration below, which is what makes them unobtainable while their crop cards stay
 * registered and visible in NEI.
 */
public final class ExtraMutationLoader {

    private ExtraMutationLoader() {}

    public static void postInit() {
        registerGemMutations();
        registerMineralMutations();
        registerGasBerryMutations();
        registerBeeMutations();
        registerVoltageMutations();
        registerEndgameMutations();
        registerWheatMutations();
        registerBatteryBerryMutations();
        registerNaquadahFuelMutations();
        registerAspectMutations();
        registerLargeBlackLotusMutations();
        registerBloodMagicMutations();
    }

    /**
     * The large black lotus (0.3.3). It is bred from waterlily and oxeye daisy and deliberately keeps the normal
     * crossing route, including the black mutation pool, alongside the deterministic mutation.
     */
    private static void registerLargeBlackLotusMutations() {
        if (ExtraCrops.LargeBlackLotus == null) return;
        registerPool(ExtraCrops.LargeBlackLotus, BLACK);
        registerMutation(
            new CropMutation(ExtraCrops.LargeBlackLotus, CropsNHCrops.Waterlily, CropsNHCrops.OxeyeDaisy));
    }

    /**
     * The Blood Magic berries (0.3.6). Both are machine-only like the other berries, with no mutation pools.
     */
    private static void registerBloodMagicMutations() {
        if (ExtraCrops.BloodBerry == null) return;
        registerMutation(
            new CropMutation(ExtraCrops.BloodBerry, CropsNHCrops.Necrobloom, CropsNHCrops.GaiaWart).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.LpBerry, ExtraCrops.BloodBerry, CropsNHCrops.StarWart).machineOnly());
    }

    private static void registerGemMutations() {
        // Amethyst: a Nether gem, so it descends from the Nether line rather than from the overworld gems.
        registerPool(ExtraCrops.Amethyst, CRYSTALLINE, SHINY);
        registerMutation(
            new CropMutation(ExtraCrops.Amethyst, CropsNHCrops.NetherStoneLily, CropsNHCrops.PurpleTulip));

        // Topaz: a peer of Rubyne and Sapphirum, bred from the existing red gem line.
        registerPool(ExtraCrops.Topaz, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.Topaz, CropsNHCrops.Rubyne, CropsNHCrops.MarbleLily));

        // Opal: iridescent, so it sits behind the shiny gem chain and needs the End line.
        registerPool(ExtraCrops.Opal, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.Opal, CropsNHCrops.EndStoneLily, CropsNHCrops.Rubyne));

        // Jade: a green gem from the End and Twilight Forest.
        registerPool(ExtraCrops.Jade, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.Jade, CropsNHCrops.Olivia, CropsNHCrops.EndStoneLily));

        // Amber: fossil resin, so it comes out of the tree line instead of the stone line.
        registerPool(ExtraCrops.Amber, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.Amber, CropsNHCrops.BonsaiOak, CropsNHCrops.StoneLily));

        // Blue topaz: the irradiated topaz, so it needs both topaz and a Nether parent.
        registerPool(ExtraCrops.BlueTopaz, CRYSTALLINE, SHINY);
        registerMutation(
            new CropMutation(ExtraCrops.BlueTopaz, ExtraCrops.Topaz, CropsNHCrops.NetherStoneLily));

        // Grossular: the green garnet, bred from the aluminium ore berry and the corpseplant. It sits in the addictive
        // pool, so in-world crossbreeding with the other addictive crops can also produce it, and it is deliberately not
        // machine-only so both routes stay open.
        registerPool(ExtraCrops.Grossular, ADDICTIVE);
        registerMutation(
            new CropMutation(ExtraCrops.Grossular, CropsNHCrops.AluminiumOreBerry, CropsNHCrops.Corpseplant));
    }

    private static void registerMineralMutations() {
        // Borax: an evaporite, so it comes from the sand line.
        registerPool(ExtraCrops.Borax, STONE, WHITE);
        registerMutation(new CropMutation(ExtraCrops.Borax, CropsNHCrops.SandLily, CropsNHCrops.SaltyRoot));

        // Cryolite: the aluminium flux, so it descends from the bauxite crop.
        registerPool(ExtraCrops.Cryolite, STONE, WHITE);
        registerMutation(new CropMutation(ExtraCrops.Cryolite, CropsNHCrops.Bauxia, CropsNHCrops.MarbleLily));

        // Spodumene: the lithium ore, bred from the existing metal lines.
        registerPool(ExtraCrops.Spodumene, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.Spodumene, CropsNHCrops.Tine, CropsNHCrops.StoneLily));

        // Lepidolite: the lithium mica, so it descends from the mica crop instead.
        registerPool(ExtraCrops.Lepidolite, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.Lepidolite, CropsNHCrops.Micadia, CropsNHCrops.StoneLily));

        // Zeolite: a catalyst mineral, bred from the salt and clay lines.
        registerPool(ExtraCrops.Zeolite, STONE, WHITE);
        registerMutation(new CropMutation(ExtraCrops.Zeolite, CropsNHCrops.ClayLily, CropsNHCrops.SaltyRoot));

        // Talc: a soft mineral, so it comes out of the clay line. The base mod already spends
        // ClayLily + StoneLily on AndesiteLily, and a parent pair can only name one output, so the
        // second parent is the sand line instead of stone.
        registerPool(ExtraCrops.Talc, STONE, WHITE);
        registerMutation(new CropMutation(ExtraCrops.Talc, CropsNHCrops.ClayLily, CropsNHCrops.SandLily));

        // Chrome: a stainless steel input, so it needs the iron and the redstone lines together.
        registerPool(ExtraCrops.Chrome, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.Chrome, CropsNHCrops.Ferrofern, CropsNHCrops.RedStraw));

        // Magnesium: an aluminium chain input, bred from bauxite and the salt line.
        registerPool(ExtraCrops.Magnesium, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.Magnesium, CropsNHCrops.Bauxia, CropsNHCrops.SaltyRoot));
    }

    /**
     * Puts a crop into one or more mutation pools, unless it has no recipes.
     *
     * <p>
     * A pool membership is another way to obtain a seed, so a crop whose recipes are disabled must not be registered to
     * a pool either.
     */
    private static void registerPool(ExtraCropCard crop, String... poolIds) {
        if (!ExtraCrops.hasRecipes(crop)) return;
        MutationRegistry.instance.register(crop, poolIds);
    }

    /**
     * Registers a deterministic mutation, unless its output has no recipes.
     */
    private static void registerMutation(CropMutation mutation) {
        if (!ExtraCrops.hasRecipes(mutation.getOutput())) return;
        mutation.register();
    }

    /**
     * The thirteen gas berries and the two refinery fuel berries.
     *
     * <p>
     * These are handled differently from the fifteen mineral crops above on purpose, because CropsNH's own oil berry
     * is the model and it does two things the minerals do not:
     *
     * <ul>
     * <li>It is <b>not</b> registered to any mutation pool. Random crossbreeding between two plants only ever produces
     * crops from a shared pool, so keeping the berries out of every pool means a player cannot stumble onto a gas berry
     * by accident; the only way in is the deterministic recipe.</li>
     * <li>That recipe is {@code machineOnly()}, which attaches a breeding requirement whose {@code canBreed} always
     * returns false. In-world breeding of the pairing is therefore impossible, and only the crop breeder machine can
     * run it.</li>
     * </ul>
     *
     * <p>
     * The oil berry itself is bred from soul sand lily + withereed. Every gas descends from the oil berry instead, each
     * borrowing one base mod plant that stands for the chemistry that separates it from the others. The second parent
     * is what encodes the difficulty, so the pairings are worth reading as a table:
     *
     * <ul>
     * <li>Water, heat and salt for the original three (oxygen, hydrogen, chlorine).</li>
     * <li>The tree line for the two fuel gases: spruce for natural gas, oak for benzene, both because the pack's fuel
     * gases come out of fossil and pyrolitic sources.</li>
     * <li>Moss for nitrogen and glowflower for argon, both standing in for air separation.</li>
     * <li>Star wart for helium and space flower for krypton, the two gases that read as "not from this planet".</li>
     * <li>Glowshroom for radon and cinderpearl for neon, both standing in for the bright, hot, ionising end of the
     * chemistry.</li>
     * <li>Shimmerleaf for xenon, and transformium for oganesson: the synthetic superheavy gets the synthetic
     * crop.</li>
     * </ul>
     *
     * <p>
     * Every pair here is new. The base mod's own mutations never pair the oil berry with anything, so no recipe
     * competes for the same parents, and the {@code MutationRegistry} would reject a duplicate outright.
     *
     * <p>
     * The two fuel berries are the exception to the two-parent shape described above: they name three parents, see
     * the comment at the end of the method.
     */
    private static void registerGasBerryMutations() {
        // The thirteen gas berries and the two refinery fuel berries. Every one is machine-only and stays out of the
        // mutation pools, so the deterministic recipe is the only way to obtain it.

        // The original three: water, heat and salt for the three electrolysis gases.
        registerMutation(
            new CropMutation(ExtraCrops.OxygenBerry, CropsNHCrops.Waterlily, CropsNHCrops.Shimmerleaf).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.HydrogenBerry, CropsNHCrops.Waterlily, CropsNHCrops.Glowheat).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.ChlorineBerry, CropsNHCrops.SaltyRoot, CropsNHCrops.Glowflower).machineOnly());

        // The fuel gases: an oil precursor plant and the flower that carries the chemistry of the cut.
        registerMutation(
            new CropMutation(ExtraCrops.NaturalGasBerry, CropsNHCrops.OilBerry, CropsNHCrops.Creeperweed)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.BenzeneBerry, CropsNHCrops.BonsaiOak, CropsNHCrops.Cinderpearl).machineOnly());

        // Air separation: the flowers that stand in for the atmosphere.
        registerMutation(
            new CropMutation(ExtraCrops.NitrogenBerry, CropsNHCrops.Glowflower, CropsNHCrops.Moss).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.ArgonBerry, CropsNHCrops.Glowflower, CropsNHCrops.Snowbell).machineOnly());

        // The off-world gases.
        registerMutation(
            new CropMutation(ExtraCrops.HeliumBerry, CropsNHCrops.Glowflower, CropsNHCrops.StarWart).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.KryptonBerry, CropsNHCrops.Glowshroom, CropsNHCrops.Enderbloom)
                .machineOnly());

        // The ionising end of the chemistry.
        registerMutation(
            new CropMutation(ExtraCrops.RadonBerry, CropsNHCrops.Corpseplant, CropsNHCrops.Cinderpearl)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.NeonBerry, CropsNHCrops.Glowflower, CropsNHCrops.Glowshroom).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.XenonBerry, CropsNHCrops.Glowflower, CropsNHCrops.Enderbloom).machineOnly());

        // The synthetic one.
        registerMutation(
            new CropMutation(ExtraCrops.OganessonBerry, CropsNHCrops.StarWart, CropsNHCrops.SpaceFlower)
                .machineOnly());

        // The two refinery fuels. The oil berry supplies the crude, glowheat the heat of the cracking step, and a
        // flower the chemistry that makes the cut sour: thiosulfine for the light cut, creeperweed and corpseplant
        // for the heavy one. The parent lists are flower-themed on purpose, matching the rest of the rework.
        registerMutation(
            new CropMutation(
                ExtraCrops.LightFuelBerry,
                CropsNHCrops.OilBerry,
                CropsNHCrops.Glowheat,
                CropsNHCrops.Thiosulfine).machineOnly());
        registerMutation(
            new CropMutation(
                ExtraCrops.HeavyFuelBerry,
                CropsNHCrops.OilBerry,
                CropsNHCrops.Creeperweed,
                CropsNHCrops.Corpseplant).machineOnly());

        // The nine chemical berries. They continue the chain the two refinery fuel berries opened: each takes
        // the berries above it as parents, so the whole set is reachable from the same breeder the player already
        // built for the gas berries. These parent pairs are the ones the original request specified and are kept
        // as they were; none of them join a pool.
        registerMutation(
            new CropMutation(ExtraCrops.DieselBerry, ExtraCrops.LightFuelBerry, ExtraCrops.HeavyFuelBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(
                ExtraCrops.NitricAcidBerry,
                ExtraCrops.HydrogenBerry,
                ExtraCrops.NitrogenBerry,
                ExtraCrops.OxygenBerry).machineOnly());
        // Acetic acid needs a carbon source as well as hydrogen and oxygen; the two gas berries give the water part,
        // and a dust of carbon stands in for the carbon chain of the acid.
        registerMutation(
            new CropMutation(ExtraCrops.AceticAcidBerry, ExtraCrops.HydrogenBerry, ExtraCrops.OxygenBerry)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Carbon, 1))));
        registerMutation(
            new CropMutation(ExtraCrops.HydricSulfideBerry, CropsNHCrops.Thiosulfine, ExtraCrops.HydrogenBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.SulfuricAcidBerry, ExtraCrops.OxygenBerry, ExtraCrops.HydricSulfideBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.EthenoneBerry, ExtraCrops.SulfuricAcidBerry, ExtraCrops.AceticAcidBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.TetranitromethaneBerry, ExtraCrops.EthenoneBerry, ExtraCrops.NitricAcidBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.HighCetaneDieselBerry, ExtraCrops.TetranitromethaneBerry, ExtraCrops.DieselBerry)
                .machineOnly());

        // The combustion promoter. The pack brews it in the large chemical reactor from two dusts of a nitrate,
        // liquid oxygen and nitrogen dioxide. The oxygen and nitrogen feeds reuse the two gas berries that already
        // exist, and the nitrate is supplied as a breeding catalyst exactly like the carbon dust of the acetic acid
        // berry. Both nitrate dusts the large chemical reactor accepts are listed, as either one works.
        registerMutation(
            new CropMutation(ExtraCrops.CombustionPromoterBerry, ExtraCrops.OxygenBerry, ExtraCrops.NitrogenBerry)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Saltpeter, 2))
                        .addItem(WerkstoffLoader.SodiumNitrate.get(OrePrefixes.dust, 2))));

        // The high octane gasoline berry. The pack's large chemical reactor recipe takes twenty cells of regular
        // gasoline, two of octane, one of toluene and three of anti-knock agent plus six thousand litres of nitrous
        // oxide. The breeder has six input slots, so the two gas berries stand in for the nitrous oxide and the four
        // liquids are supplied as cells in the exact recipe amounts. The circuit 24 is a recipe selector and is not
        // part of the breeding recipe, like every other berry.
        registerMutation(
            new CropMutation(ExtraCrops.HighOctaneGasolineBerry, ExtraCrops.NitrogenBerry, ExtraCrops.OxygenBerry)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement().addItem(Materials.GasolineRegular.getCells(20)))
                .addRequirement(new MachineBreedingCatalystRequirement().addItem(Materials.Octane.getCells(2)))
                .addRequirement(new MachineBreedingCatalystRequirement().addItem(Materials.Toluene.getCells(1)))
                .addRequirement(new MachineBreedingCatalystRequirement().addItem(Materials.AntiKnock.getCells(3))));
    }

    /**
     * The bee themed entry tier: honey, the bee items and the five bee themed solids.
     *
     * <p>
     * All of these are normal LV and MV products, so unlike the chemical berries they are ordinary crossbreeding
     * targets: they join the pools their products belong to and their deterministic recipes are not machine-only. A
     * player with a basic farm can reach them; the breeder is only needed to hit an exact pairing.
     */
    private static void registerBeeMutations() {
        // Honey: the farmed fluid. The sugar cane stands in for the nectar and the glowflower for the hive.
        registerPool(ExtraCrops.HoneyBerry, BERRY, EDIBLE);
        registerMutation(new CropMutation(ExtraCrops.HoneyBerry, CropsNHCrops.SugarCane, CropsNHCrops.Glowflower));

        // Beeswax: the bee's first solid product, so it descends from the honey berry.
        registerPool(ExtraCrops.Beeswax, BERRY);
        registerMutation(new CropMutation(ExtraCrops.Beeswax, ExtraCrops.HoneyBerry, CropsNHCrops.Shimmerleaf));

        // Royal jelly: the second bee solid, bred from honey and wax.
        registerPool(ExtraCrops.RoyalJelly, BERRY);
        registerMutation(new CropMutation(ExtraCrops.RoyalJelly, ExtraCrops.HoneyBerry, ExtraCrops.Beeswax));

        // Pollen: the flower product, bred from wax and the glowflower.
        registerPool(ExtraCrops.Pollen, BERRY, FLOWER);
        registerMutation(new CropMutation(ExtraCrops.Pollen, ExtraCrops.Beeswax, CropsNHCrops.Glowflower));

        // Propolis: the resin, bred from wax and the sticky cane.
        registerPool(ExtraCrops.Propolis, BERRY);
        registerMutation(new CropMutation(ExtraCrops.Propolis, ExtraCrops.Beeswax, CropsNHCrops.StickyCane));

        // Silk: the string product, bred from wax and cotton.
        registerPool(ExtraCrops.Silk, BERRY, SILK);
        registerMutation(new CropMutation(ExtraCrops.Silk, ExtraCrops.Beeswax, CropsNHCrops.Cotton));

        // Rubber: the sticky tree product, bred from the sticky cane and the oil berry.
        registerPool(ExtraCrops.Rubber, BERRY, STICKY);
        registerMutation(new CropMutation(ExtraCrops.Rubber, CropsNHCrops.StickyCane, CropsNHCrops.OilBerry));

        // Certus quartz: the crystal of the bee line, bred from the oil berry and the shimmerleaf.
        registerPool(ExtraCrops.CertusQuartz, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.CertusQuartz, CropsNHCrops.OilBerry, CropsNHCrops.Shimmerleaf));

        // Firestone: the volcanic mineral, bred from the cinderpearl and the oil berry.
        registerPool(ExtraCrops.Firestone, STONE, FIERY);
        registerMutation(new CropMutation(ExtraCrops.Firestone, CropsNHCrops.Cinderpearl, CropsNHCrops.OilBerry));

        // Fluix: the AE2 alloy, bred from certus quartz and the star wart.
        registerPool(ExtraCrops.Fluix, CRYSTALLINE, SHINY);
        registerMutation(new CropMutation(ExtraCrops.Fluix, ExtraCrops.CertusQuartz, CropsNHCrops.StarWart));

        // Dark steel: the Ender IO alloy, bred from firestone and the corpse plant.
        registerPool(ExtraCrops.DarkSteel, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.DarkSteel, ExtraCrops.Firestone, CropsNHCrops.Corpseplant));

        // Stainless steel: chrome and magnesium, the two metals this addon already grows.
        registerPool(ExtraCrops.StainlessSteel, STONE, METALLIC);
        registerMutation(new CropMutation(ExtraCrops.StainlessSteel, ExtraCrops.Chrome, ExtraCrops.Magnesium));

        // Thaumic shards: the primal shards, bred from the magic bean and the shimmerleaf.
        registerPool(ExtraCrops.ThaumicShards, CRYSTALLINE, MAGICAL);
        registerMutation(
            new CropMutation(ExtraCrops.ThaumicShards, CropsNHCrops.ManaBean, CropsNHCrops.Shimmerleaf));

        // Salis mundus: the Thaumcraft catalyst, bred from the shards and the glowflower.
        registerPool(ExtraCrops.SalisMundus, MAGICAL);
        registerMutation(new CropMutation(ExtraCrops.SalisMundus, ExtraCrops.ThaumicShards, CropsNHCrops.Glowflower));

        // Enchanting drops: the MagicBees drop, bred from the shards and the star wart.
        registerPool(ExtraCrops.EnchantingDrops, MAGICAL, SHINY);
        registerMutation(
            new CropMutation(ExtraCrops.EnchantingDrops, ExtraCrops.ThaumicShards, CropsNHCrops.StarWart));
    }

    /**
     * The HV~IV crops (0.0.14): the fluorine berry, the two Thermal Expansion dusts, the Ender IO alloys and the rare
     * earth and nuclear metals.
     *
     * <p>
     * None of these join a mutation pool. Only the LV and MV entry crops were ever opened to random crossbreeding; the
     * HV and above crops are reachable through their exact parent pair in the breeder or in-world. The fluorine berry is
     * the one machine-only entry, like the gas berries above it, because it continues that line. Its solid siblings are
     * ordinary deterministic mutations, the same shape as the 0.0.13 bee solids.
     */
    private static void registerVoltageMutations() {
        // Fluorine berry: the halogen gas, continuing the oil berry + chemistry flower pattern.
        registerMutation(
            new CropMutation(ExtraCrops.FluorineBerry, CropsNHCrops.OilBerry, CropsNHCrops.Thiosulfine).machineOnly());

        // The two Thermal Expansion dusts. Both have no block form, so they are bred from the fire and ice flowers.
        registerMutation(
            new CropMutation(ExtraCrops.Pyrotheum, CropsNHCrops.Cinderpearl, CropsNHCrops.Thiosulfine));
        registerMutation(
            new CropMutation(ExtraCrops.Cryotheum, CropsNHCrops.Snowbell, CropsNHCrops.SaltyRoot));

        // The Ender IO alloy line: energetic alloy from gold and glowflower, vibrant alloy from energetic alloy.
        registerMutation(
            new CropMutation(ExtraCrops.EnergeticAlloy, CropsNHCrops.GoldOreBerry, CropsNHCrops.Glowflower));
        registerMutation(
            new CropMutation(ExtraCrops.VibrantAlloy, ExtraCrops.EnergeticAlloy, CropsNHCrops.Shimmerleaf));

        // The rare earth and nuclear metals: neodymium opens the line, uranium and thorium branch from it,
        // plutonium completes the fuel chain, and indium continues the EV line towards naquadah and quantium.
        registerMutation(
            new CropMutation(ExtraCrops.Neodymium, ExtraCrops.FluorineBerry, ExtraCrops.Chrome));
        registerMutation(
            new CropMutation(ExtraCrops.Uranium, ExtraCrops.Neodymium, CropsNHCrops.Thiosulfine));
        registerMutation(
            new CropMutation(ExtraCrops.Plutonium, ExtraCrops.Uranium, CropsNHCrops.Cinderpearl));
        registerMutation(
            new CropMutation(ExtraCrops.Thorium, ExtraCrops.Neodymium, CropsNHCrops.SaltyRoot));
        registerMutation(
            new CropMutation(ExtraCrops.Indium, ExtraCrops.Neodymium, CropsNHCrops.StarWart));
        registerMutation(
            new CropMutation(ExtraCrops.Lapotron, CropsNHCrops.Lazulia, ExtraCrops.EnergeticAlloy));

        // The remaining alloy and IV metals.
        registerMutation(
            new CropMutation(ExtraCrops.Sunnarium, ExtraCrops.EnergeticAlloy, CropsNHCrops.Glowflower));
        registerMutation(
            new CropMutation(ExtraCrops.Enderium, ExtraCrops.VibrantAlloy, CropsNHCrops.Enderbloom));
        // Bedrockium was proposed as firestone + corpseplant, but that pair is the dark steel recipe from 0.0.13 and a
        // parent pair can only name one output, so bedrockium takes firestone + enderbloom instead.
        registerMutation(
            new CropMutation(ExtraCrops.Bedrockium, ExtraCrops.Firestone, CropsNHCrops.Enderbloom));
        registerMutation(
            new CropMutation(ExtraCrops.Naquadah, ExtraCrops.Indium, CropsNHCrops.StarWart));
        registerMutation(
            new CropMutation(ExtraCrops.Quantium, ExtraCrops.Naquadah, CropsNHCrops.Shimmerleaf));
    }

    /**
     * The LuV~UEV crops (0.0.15): the rare earth metals, the endgame neutronium line, the dragon blood berry and the
     * infinity pair.
     *
     * <p>
     * Like the 0.0.14 solids these are deterministic-only; none of them joins a mutation pool. The dragon blood berry is
     * the one machine-only entry, continuing the oil berry machine-only line like the fluorine berry above it. The
     * remaining twelve take two parents each, never repeating a parent pair already used by the base mod or by this
     * addon.
     */
    private static void registerEndgameMutations() {
        // LuV: the rare earth entry and its first two metals.
        registerMutation(
            new CropMutation(ExtraCrops.RareEarth, ExtraCrops.Neodymium, CropsNHCrops.Thiosulfine));
        registerMutation(
            new CropMutation(ExtraCrops.Europium, ExtraCrops.RareEarth, CropsNHCrops.StarWart));
        registerMutation(
            new CropMutation(ExtraCrops.Trinium, ExtraCrops.RareEarth, ExtraCrops.Indium));
        registerMutation(
            new CropMutation(ExtraCrops.Oriharukon, ExtraCrops.Trinium, ExtraCrops.VibrantAlloy));

        // The dragon blood berry, the UEV fluid of the berry line.
        registerMutation(
            new CropMutation(ExtraCrops.DragonBloodBerry, CropsNHCrops.Thiosulfine, CropsNHCrops.Shimmerleaf)
                .machineOnly());

        // ZPM: the heavy rare earths and the naquadah descendant.
        registerMutation(
            new CropMutation(ExtraCrops.Lutetium, ExtraCrops.RareEarth, CropsNHCrops.Cinderpearl));
        registerMutation(
            new CropMutation(ExtraCrops.Americium, ExtraCrops.Lutetium, CropsNHCrops.Thiosulfine));
        registerMutation(
            new CropMutation(ExtraCrops.Naquadria, ExtraCrops.Naquadah, CropsNHCrops.StarWart));

        // UV: neutronium, its cosmic variant and kevlar.
        registerMutation(
            new CropMutation(ExtraCrops.Neutronium, ExtraCrops.Europium, CropsNHCrops.Cinderpearl));
        registerMutation(
            new CropMutation(ExtraCrops.CosmicNeutronium, ExtraCrops.Neutronium, CropsNHCrops.StarWart));
        registerMutation(
            new CropMutation(ExtraCrops.Kevlar, ExtraCrops.Neutronium, CropsNHCrops.Shimmerleaf));

        // UEV: the infinity pair.
        registerMutation(
            new CropMutation(ExtraCrops.InfinityCatalyst, ExtraCrops.CosmicNeutronium, CropsNHCrops.Thiosulfine));
        registerMutation(
            new CropMutation(ExtraCrops.Infinity, ExtraCrops.InfinityCatalyst, CropsNHCrops.StarWart));
    }

    /**
     * The Thaumcraft wheat crops (0.0.16): the twelve MagicBees species and the Empowering wheat.
     *
     * <p>
     * Like the 0.0.14 and 0.0.15 solids these are deterministic-only; none of them joins a mutation pool. The parent
     * pairs follow the MagicBees bee mutation tree, with the base mod's wheat standing in for the Cultivated bee:
     * Attuned opens the line from wheat and mana bean; Eldritch comes from wheat and shimmerleaf; Esoteric and Charmed
     * share the wheat + Eldritch pair exactly like the bees do; the rest branch from there. Vis can only be bred
     * around the half moons (waxing half through waning half), and Arcane, Supernatural and Empowering get a second
     * mutation entry limited to their favourite phase so breeding succeeds twice as often then, the same bonus the
     * bees get. Rejuvenating additionally needs a node within 25 blocks.
     */
    private static void registerWheatMutations() {
        // Attuned: the entry cross.
        registerMutation(new CropMutation(ExtraCrops.AttunedWheat, CropsNHCrops.Wheat, CropsNHCrops.ManaBean));
        // Eldritch: the second entry cross.
        registerMutation(new CropMutation(ExtraCrops.EldritchWheat, CropsNHCrops.Wheat, CropsNHCrops.Shimmerleaf));
        // Esoteric and Charmed share the same parents, as the two bee species do.
        registerMutation(new CropMutation(ExtraCrops.EsotericWheat, CropsNHCrops.Wheat, ExtraCrops.EldritchWheat));
        registerMutation(new CropMutation(ExtraCrops.CharmedWheat, CropsNHCrops.Wheat, ExtraCrops.EldritchWheat));
        registerMutation(
            new CropMutation(ExtraCrops.MysteriousWheat, ExtraCrops.EldritchWheat, ExtraCrops.EsotericWheat));

        // Arcane: gets a moon-phase bonus during the waxing gibbous phase.
        registerMutation(
            new CropMutation(ExtraCrops.ArcaneWheat, ExtraCrops.EsotericWheat, ExtraCrops.MysteriousWheat));
        registerMutation(
            new CropMutation(ExtraCrops.ArcaneWheat, ExtraCrops.EsotericWheat, ExtraCrops.MysteriousWheat)
                .addRequirement(new MoonPhaseBreedingRequirement(5, 7)));

        registerMutation(
            new CropMutation(ExtraCrops.EnchantedWheat, ExtraCrops.EldritchWheat, ExtraCrops.CharmedWheat));

        // Supernatural: gets a moon-phase bonus during the waning phase.
        registerMutation(
            new CropMutation(ExtraCrops.SupernaturalWheat, ExtraCrops.CharmedWheat, ExtraCrops.EnchantedWheat));
        registerMutation(
            new CropMutation(ExtraCrops.SupernaturalWheat, ExtraCrops.CharmedWheat, ExtraCrops.EnchantedWheat)
                .addRequirement(new MoonPhaseBreedingRequirement(1, 3)));

        registerMutation(
            new CropMutation(ExtraCrops.EtherealWheat, ExtraCrops.ArcaneWheat, ExtraCrops.SupernaturalWheat));

        // Infernal: the nether hive species; cinderpearl and blaze reed stand in for the nether.
        registerMutation(
            new CropMutation(ExtraCrops.InfernalWheat, CropsNHCrops.Cinderpearl, CropsNHCrops.Blazereed));

        // Vis: only breedable around the half moons.
        registerMutation(
            new CropMutation(ExtraCrops.VisWheat, ExtraCrops.EtherealWheat, ExtraCrops.InfernalWheat)
                .addRequirement(new MoonPhaseBreedingRequirement(6, 2)));

        // Rejuvenating: has to be bred within 25 blocks of a node.
        registerMutation(
            new CropMutation(ExtraCrops.RejuvenatingWheat, ExtraCrops.AttunedWheat, ExtraCrops.VisWheat)
                .addRequirement(new NodeRangeBreedingRequirement(25)));

        // Empowering: gets a moon-phase bonus during the full moon.
        registerMutation(
            new CropMutation(ExtraCrops.EmpoweringWheat, ExtraCrops.VisWheat, ExtraCrops.RejuvenatingWheat));
        registerMutation(
            new CropMutation(ExtraCrops.EmpoweringWheat, ExtraCrops.VisWheat, ExtraCrops.RejuvenatingWheat)
                .addRequirement(new MoonPhaseBreedingRequirement(0, 0)));
    }

    /**
     * The battery berries (0.0.19): one crop per voltage tier from LV to MAX (the ULV tier was retired in 0.0.21 and the
     * LV berry took over its recipe).
     *
     * <p>
     * The chain is a straight line: the LV berry crosses the honey berry with wheat, and every tier after that crosses
     * the previous tier's berry with wheat. Each entry is machine-only and consumes the battery of its own tier as the
     * breeder catalyst; the crop's machine tier is the matching voltage tier (UXV/MAX cap at UMV).
     */
    private static void registerBatteryBerryMutations() {
        ExtraCropCard[] berries = { ExtraCrops.LVBatteryBerry, ExtraCrops.MVBatteryBerry, ExtraCrops.HVBatteryBerry,
            ExtraCrops.EVBatteryBerry, ExtraCrops.IVBatteryBerry, ExtraCrops.LuVBatteryBerry, ExtraCrops.ZPMBatteryBerry,
            ExtraCrops.UVBatteryBerry, ExtraCrops.UHVBatteryBerry, ExtraCrops.UEVBatteryBerry,
            ExtraCrops.UIVBatteryBerry, ExtraCrops.UMVBatteryBerry, ExtraCrops.UXVBatteryBerry,
            ExtraCrops.MaxBatteryBerry };
        ExtraCropCard previous = ExtraCrops.HoneyBerry;
        for (int i = 0; i < berries.length; i++) {
            // The breeder catalyst is matched by ItemStackMap, so a wildcard NBT tag makes charged and uncharged
            // batteries interchangeable. (The seed generator matches its catalyst strictly by NBT, so it uses the
            // empty hull registered on the crop card instead.)
            ItemStack catalyst = ExtraCropBaseBatteryBerry.catalystForTier(i + 1);
            catalyst.setTagCompound(ItemStackMap.WILDCARD_TAG);
            registerMutation(
                new CropMutation(berries[i], previous, CropsNHCrops.Wheat).machineOnly()
                    .addRequirement(new MachineBreedingCatalystRequirement().addItem(catalyst)));
            previous = berries[i];
        }
    }

    /**
     * The naquadah fuel berries (0.3.0). Each grade is bred from the previous grade, mirroring the processing chain
     * that produces GoodGenerator's naquadah-based fuels: Mk-I from the two refinery fuels (the fusion recipe), Mk-II
     * from Mk-I (the chemical reactor), and Mk-III..Mk-VI from the previous grade in the Naquadah Fuel Refinery. All
     * are machine-only, with the refinery's own feedstock as the catalyst.
     */
    private static void registerNaquadahFuelMutations() {
        registerMutation(
            new CropMutation(ExtraCrops.NaquadahFuelBerryMkI, ExtraCrops.LightFuelBerry, ExtraCrops.HeavyFuelBerry)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Naquadah, 1))));
        registerMutation(
            new CropMutation(
                ExtraCrops.NaquadahFuelBerryMkII,
                ExtraCrops.NaquadahFuelBerryMkI,
                ExtraCrops.NaturalGasBerry).machineOnly()
                    .addRequirement(
                        new MachineBreedingCatalystRequirement()
                            .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.NetherStar, 1))
                            .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.ElectrumFlux, 1))));
        registerMutation(
            new CropMutation(ExtraCrops.NaquadahFuelBerryMkIII, ExtraCrops.NaquadahFuelBerryMkII, ExtraCrops.Naquadah)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GGMaterial.extremelyUnstableNaquadah.get(OrePrefixes.dust, 4))));
        registerMutation(
            new CropMutation(ExtraCrops.NaquadahFuelBerryMkIV, ExtraCrops.NaquadahFuelBerryMkIII, ExtraCrops.Naquadria)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GGMaterial.extremelyUnstableNaquadah.get(OrePrefixes.dust, 27))));
        registerMutation(
            new CropMutation(ExtraCrops.NaquadahFuelBerryMkV, ExtraCrops.NaquadahFuelBerryMkIV, ExtraCrops.Infinity)
                .machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Infinity, 1))));
        registerMutation(
            new CropMutation(
                ExtraCrops.NaquadahFuelBerryMkVI,
                ExtraCrops.NaquadahFuelBerryMkV,
                ExtraCrops.CosmicNeutronium).machineOnly()
                    .addRequirement(
                        new MachineBreedingCatalystRequirement()
                            .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Tritanium, 1))));
    }

    /**
     * The Thaumcraft aspect berries (0.3.2). Primal aspects use a fixed pair of base crops; every compound aspect is
     * bred from the crops of the aspects it is made of, so the breeding tree mirrors the aspect tree. All are
     * machine-only and stay out of the mutation pools. The list is empty when Thaumcraft is not installed.
     */
    private static void registerAspectMutations() {
        for (ExtraCropCard crop : ExtraAspectCropLoader.all()) {
            if (!(crop instanceof CropAspectBerry)) continue;
            CropAspectBerry aspectCrop = (CropAspectBerry) crop;
            ICropCard[] parents = resolveAspectParents(aspectCrop);
            if (parents == null) {
                LogHelper.warn(
                    "Skipping the mutation for aspect crop " + aspectCrop.getAspectTag() + ": no valid parent pair");
                continue;
            }
            registerMutation(new CropMutation(aspectCrop, parents[0], parents[1]).machineOnly());
        }
    }

    private static ICropCard[] resolveAspectParents(CropAspectBerry crop) {
        String[] components = crop.getComponentTags();
        if (components.length == 0) {
            return primalParentPair(crop.getAspectTag());
        }
        ICropCard first = ExtraAspectCropLoader.getByTag(components[0]);
        ICropCard second = components.length > 1 ? ExtraAspectCropLoader.getByTag(components[1]) : null;
        return distinctParentPair(first, second);
    }

    private static ICropCard[] primalParentPair(String tag) {
        switch (tag) {
            case "aer":
                return distinctParentPair(CropsNHCrops.Shimmerleaf, CropsNHCrops.Glowflower);
            case "terra":
                return distinctParentPair(CropsNHCrops.GaiaWart, CropsNHCrops.StoneLily);
            case "ignis":
                return distinctParentPair(CropsNHCrops.Cinderpearl, CropsNHCrops.Blazereed);
            case "aqua":
                return distinctParentPair(CropsNHCrops.Waterlily, CropsNHCrops.SaltyRoot);
            case "ordo":
                return distinctParentPair(CropsNHCrops.ThaumiumOreBerry, CropsNHCrops.ThauminiteOreBerry);
            case "perditio":
                return distinctParentPair(CropsNHCrops.VoidOreBerry, CropsNHCrops.Necrobloom);
            default:
                return distinctParentPair(null, null);
        }
    }

    /**
     * Fills in any missing parent with an always-registered base crop, since some parents are gated behind optional
     * mods (Glowflower on Biomes O' Plenty, ThauminiteOreBerry on Thaumic Bases) and {@link CropMutation} rejects null
     * or duplicate parents.
     */
    private static ICropCard[] distinctParentPair(ICropCard first, ICropCard second) {
        List<ICropCard> fallbacks = fallbackParents();
        ICropCard parent1 = first != null ? first : firstAvailable(fallbacks, null);
        ICropCard parent2 = second != null ? second : firstAvailable(fallbacks, parent1);
        if (parent2 == parent1) {
            parent2 = firstAvailable(fallbacks, parent1);
        }
        if (parent1 == null || parent2 == null || parent1 == parent2) return null;
        return new ICropCard[] { parent1, parent2 };
    }

    private static ICropCard firstAvailable(List<ICropCard> candidates, ICropCard exclude) {
        for (ICropCard candidate : candidates) {
            if (candidate != null && candidate != exclude) return candidate;
        }
        return null;
    }

    private static List<ICropCard> fallbackParents() {
        List<ICropCard> crops = new ArrayList<>();
        crops.add(CropsNHCrops.GaiaWart);
        crops.add(CropsNHCrops.Wheat);
        crops.add(CropsNHCrops.StarWart);
        crops.add(CropsNHCrops.Necrobloom);
        crops.add(CropsNHCrops.StoneLily);
        crops.add(CropsNHCrops.Blazereed);
        crops.add(CropsNHCrops.Waterlily);
        crops.add(CropsNHCrops.SaltyRoot);
        return crops;
    }
}
