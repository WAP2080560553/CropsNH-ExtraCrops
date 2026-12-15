package com.cropsnhextra.loaders;

import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.ADDICTIVE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.CRYSTALLINE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.METALLIC;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.SHINY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.STONE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.WHITE;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.crops.ExtraCrops;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;
import com.gtnewhorizon.cropsnh.farming.registries.MutationRegistry;

import bartworks.system.material.WerkstoffLoader;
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
 * Every crop gets both: a pool membership so it can appear from ordinary crossbreeding, and a deterministic mutation so a
 * player who knows the recipe can build it in a breeder. The parents are base mod crops except for blue topaz, which
 * takes this addon's own topaz as a parent; that is safe because {@link com.cropsnhextra.crops.ExtraCropLoader} registers
 * every crop before this class runs, so the parent is already in the registry.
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
        // The original three: oil plus the agent that separates the gas out.
        registerMutation(
            new CropMutation(ExtraCrops.OxygenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Waterlily).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.HydrogenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowheat).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.ChlorineBerry, CropsNHCrops.OilBerry, CropsNHCrops.SaltyRoot).machineOnly());

        // The fuel gases, out of the tree line.
        registerMutation(
            new CropMutation(ExtraCrops.NaturalGasBerry, CropsNHCrops.OilBerry, CropsNHCrops.BonsaiSpruce)
                .machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.BenzeneBerry, CropsNHCrops.OilBerry, CropsNHCrops.BonsaiOak).machineOnly());

        // Air separation.
        registerMutation(
            new CropMutation(ExtraCrops.NitrogenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Moss).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.ArgonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowflower).machineOnly());

        // The off-world gases.
        registerMutation(
            new CropMutation(ExtraCrops.HeliumBerry, CropsNHCrops.OilBerry, CropsNHCrops.StarWart).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.KryptonBerry, CropsNHCrops.OilBerry, CropsNHCrops.SpaceFlower).machineOnly());

        // The ionising end of the chemistry.
        registerMutation(
            new CropMutation(ExtraCrops.RadonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowshroom).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.NeonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Cinderpearl).machineOnly());
        registerMutation(
            new CropMutation(ExtraCrops.XenonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Shimmerleaf).machineOnly());

        // The synthetic one.
        registerMutation(
            new CropMutation(ExtraCrops.OganessonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Transformium)
                .machineOnly());

        // The two refinery fuels. These are the only three-parent mutations this addon declares: the fuels are the
        // one place the chain has to show both a source and a separator, and the base mod has no single crop that
        // stands for "oil plus hydrogen plus the thing that removes the sulfur", which is what the distillation
        // cut actually is. So the recipe names all three stages: the oil berry, the hydrogen berry for the
        // hydrogenation step, and a plant that carries the chemistry that makes the cut sour - thiosulfine for the
        // light cut, creeperweed for the heavy one.
        //
        // Three parents need no extra machinery: MutationRegistry sorts and de-duplicates the parents into a lookup
        // key, and the breeder's smallest tier already has three input slots, so a three-parent mutation still fits
        // the machine a player builds first.
        registerMutation(
            new CropMutation(
                ExtraCrops.LightFuelBerry,
                CropsNHCrops.OilBerry,
                ExtraCrops.HydrogenBerry,
                CropsNHCrops.Thiosulfine).machineOnly());
        registerMutation(
            new CropMutation(
                ExtraCrops.HeavyFuelBerry,
                CropsNHCrops.OilBerry,
                ExtraCrops.HydrogenBerry,
                CropsNHCrops.Creeperweed).machineOnly());

        // The eight chemical berries. They continue the chain the two refinery fuel berries opened: each
        // takes two of the berries already above it as parents, so the whole set is reachable from the
        // same breeder the player already built for the gas berries. None of them join a pool, and all
        // are machine-only like the rest of the berry set.
        registerMutation(
            new CropMutation(ExtraCrops.DieselBerry, ExtraCrops.LightFuelBerry, ExtraCrops.HeavyFuelBerry)
                .machineOnly());
        registerMutation(
            new CropMutation(
                ExtraCrops.NitricAcidBerry,
                ExtraCrops.HydrogenBerry,
                ExtraCrops.NitrogenBerry,
                ExtraCrops.OxygenBerry).machineOnly());
        // Acetic acid needs a carbon source as well as hydrogen and oxygen; the two gas berries give
        // the water part, and a dust of carbon stands in for the carbon chain of the acid.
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
            new CropMutation(
                ExtraCrops.TetranitromethaneBerry,
                ExtraCrops.EthenoneBerry,
                ExtraCrops.NitricAcidBerry).machineOnly());
        registerMutation(
            new CropMutation(
                ExtraCrops.HighCetaneDieselBerry,
                ExtraCrops.TetranitromethaneBerry,
                ExtraCrops.DieselBerry).machineOnly());

        // The combustion promoter. The pack brews it in the large chemical reactor from two dusts of a
        // nitrate, liquid oxygen and nitrogen dioxide. The oxygen and nitrogen feeds reuse the two gas
        // berries that already exist (so no new recipe is added for them), and the nitrate is supplied
        // as a breeding catalyst exactly like the carbon dust of the acetic acid berry. Both nitrate
        // dusts the large chemical reactor accepts are listed, as either one works in the pack's recipe.
        registerMutation(
            new CropMutation(
                ExtraCrops.CombustionPromoterBerry,
                ExtraCrops.OxygenBerry,
                ExtraCrops.NitrogenBerry).machineOnly()
                .addRequirement(
                    new MachineBreedingCatalystRequirement()
                        .addItem(GTOreDictUnificator.get(OrePrefixes.dust, Materials.Saltpeter, 2))
                        .addItem(WerkstoffLoader.SodiumNitrate.get(OrePrefixes.dust, 2))));
    }
}
