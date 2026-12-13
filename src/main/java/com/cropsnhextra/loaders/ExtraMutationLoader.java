package com.cropsnhextra.loaders;

import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.CRYSTALLINE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.METALLIC;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.SHINY;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.STONE;
import static com.gtnewhorizon.cropsnh.api.CropsNHMutationPools.WHITE;

import com.cropsnhextra.crops.ExtraCrops;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.registries.MutationRegistry;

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
        MutationRegistry.instance.register(ExtraCrops.Amethyst, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Amethyst, CropsNHCrops.NetherStoneLily, CropsNHCrops.PurpleTulip).register();

        // Topaz: a peer of Rubyne and Sapphirum, bred from the existing red gem line.
        MutationRegistry.instance.register(ExtraCrops.Topaz, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Topaz, CropsNHCrops.Rubyne, CropsNHCrops.MarbleLily).register();

        // Opal: iridescent, so it sits behind the shiny gem chain and needs the End line.
        MutationRegistry.instance.register(ExtraCrops.Opal, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Opal, CropsNHCrops.EndStoneLily, CropsNHCrops.Rubyne).register();

        // Jade: a green gem from the End and Twilight Forest.
        MutationRegistry.instance.register(ExtraCrops.Jade, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Jade, CropsNHCrops.Olivia, CropsNHCrops.EndStoneLily).register();

        // Amber: fossil resin, so it comes out of the tree line instead of the stone line.
        MutationRegistry.instance.register(ExtraCrops.Amber, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Amber, CropsNHCrops.BonsaiOak, CropsNHCrops.StoneLily).register();

        // Blue topaz: the irradiated topaz, so it needs both topaz and a Nether parent.
        MutationRegistry.instance.register(ExtraCrops.BlueTopaz, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.BlueTopaz, ExtraCrops.Topaz, CropsNHCrops.NetherStoneLily).register();

        // Grossular: the green garnet, bred from the base mod's garnet crop.
        MutationRegistry.instance.register(ExtraCrops.Grossular, CRYSTALLINE, SHINY);
        new CropMutation(ExtraCrops.Grossular, CropsNHCrops.Garnydinia, CropsNHCrops.MarbleLily).register();
    }

    private static void registerMineralMutations() {
        // Borax: an evaporite, so it comes from the sand line.
        MutationRegistry.instance.register(ExtraCrops.Borax, STONE, WHITE);
        new CropMutation(ExtraCrops.Borax, CropsNHCrops.SandLily, CropsNHCrops.SaltyRoot).register();

        // Cryolite: the aluminium flux, so it descends from the bauxite crop.
        MutationRegistry.instance.register(ExtraCrops.Cryolite, STONE, WHITE);
        new CropMutation(ExtraCrops.Cryolite, CropsNHCrops.Bauxia, CropsNHCrops.MarbleLily).register();

        // Spodumene: the lithium ore, bred from the existing metal lines.
        MutationRegistry.instance.register(ExtraCrops.Spodumene, STONE, METALLIC);
        new CropMutation(ExtraCrops.Spodumene, CropsNHCrops.Tine, CropsNHCrops.StoneLily).register();

        // Lepidolite: the lithium mica, so it descends from the mica crop instead.
        MutationRegistry.instance.register(ExtraCrops.Lepidolite, STONE, METALLIC);
        new CropMutation(ExtraCrops.Lepidolite, CropsNHCrops.Micadia, CropsNHCrops.StoneLily).register();

        // Zeolite: a catalyst mineral, bred from the salt and clay lines.
        MutationRegistry.instance.register(ExtraCrops.Zeolite, STONE, WHITE);
        new CropMutation(ExtraCrops.Zeolite, CropsNHCrops.ClayLily, CropsNHCrops.SaltyRoot).register();

        // Talc: a soft mineral, so it comes out of the clay line. The base mod already spends
        // ClayLily + StoneLily on AndesiteLily, and a parent pair can only name one output, so the
        // second parent is the sand line instead of stone.
        MutationRegistry.instance.register(ExtraCrops.Talc, STONE, WHITE);
        new CropMutation(ExtraCrops.Talc, CropsNHCrops.ClayLily, CropsNHCrops.SandLily).register();

        // Chrome: a stainless steel input, so it needs the iron and the redstone lines together.
        MutationRegistry.instance.register(ExtraCrops.Chrome, STONE, METALLIC);
        new CropMutation(ExtraCrops.Chrome, CropsNHCrops.Ferrofern, CropsNHCrops.RedStraw).register();

        // Magnesium: an aluminium chain input, bred from bauxite and the salt line.
        MutationRegistry.instance.register(ExtraCrops.Magnesium, STONE, METALLIC);
        new CropMutation(ExtraCrops.Magnesium, CropsNHCrops.Bauxia, CropsNHCrops.SaltyRoot).register();
    }

    /**
     * The three gas berries.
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
     * The oil berry itself is bred from soul sand lily + withereed. All three gases descend from the oil berry instead,
     * each borrowing one base mod plant that stands for the chemistry that separates it from the others: water for
     * oxygen, heat for hydrogen, salt for chlorine. The pairs are new (no base mod or addon mutation uses them), so no
     * two recipes compete for the same parents.
     */
    private static void registerGasBerryMutations() {
        // Oxygen: oil plus water. The oil berry is the parent that is already in the breeder, so this is the cheapest
        // of the three to reach.
        new CropMutation(ExtraCrops.OxygenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Waterlily).machineOnly()
            .register();

        // Hydrogen: oil plus heat, standing in for steam reforming.
        new CropMutation(ExtraCrops.HydrogenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowheat).machineOnly()
            .register();

        // Chlorine: oil plus salt, standing in for brine electrolysis.
        new CropMutation(ExtraCrops.ChlorineBerry, CropsNHCrops.OilBerry, CropsNHCrops.SaltyRoot).machineOnly()
            .register();
    }
}
