package com.cropsnhextra.loaders;

import com.cropsnhextra.crops.ExtraCrops;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;

/**
 * Wires this addon's crops into CropsNH's breeding system.
 *
 * <p>
 * There is only one thing to do here, and it is deliberately not the obvious one. A crop normally becomes reachable in
 * two ways: {@code MutationRegistry.register(crop, pools...)} puts it into a random crossbreeding pool, and a
 * {@code CropMutation} declares one exact parent pair. Both are done for the base mod's own crops.
 *
 * <p>
 * The gas berries get the second and not the first, because CropsNH's own oil berry is the model and it does the same:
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
 * An earlier version of this addon also registered gem, mineral and metal crops, and those did go into the
 * {@code CRYSTALLINE}, {@code SHINY}, {@code STONE}, {@code METALLIC} and {@code WHITE} pools so they could be
 * crossbred. That is gone with the crops themselves.
 */
public final class ExtraMutationLoader {

    private ExtraMutationLoader() {}

    public static void postInit() {
        registerGasBerryMutations();
    }

    private static void registerGasBerryMutations() {
        // The original three: oil plus the agent that separates the gas out.
        new CropMutation(ExtraCrops.OxygenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Waterlily).machineOnly()
            .register();
        new CropMutation(ExtraCrops.HydrogenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowheat).machineOnly()
            .register();
        new CropMutation(ExtraCrops.ChlorineBerry, CropsNHCrops.OilBerry, CropsNHCrops.SaltyRoot).machineOnly()
            .register();

        // The fuel gases, out of the tree line.
        new CropMutation(ExtraCrops.NaturalGasBerry, CropsNHCrops.OilBerry, CropsNHCrops.BonsaiSpruce).machineOnly()
            .register();
        new CropMutation(ExtraCrops.BenzeneBerry, CropsNHCrops.OilBerry, CropsNHCrops.BonsaiOak).machineOnly()
            .register();

        // Air separation.
        new CropMutation(ExtraCrops.NitrogenBerry, CropsNHCrops.OilBerry, CropsNHCrops.Moss).machineOnly()
            .register();
        new CropMutation(ExtraCrops.ArgonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowflower).machineOnly()
            .register();

        // The off-world gases.
        new CropMutation(ExtraCrops.HeliumBerry, CropsNHCrops.OilBerry, CropsNHCrops.StarWart).machineOnly()
            .register();
        new CropMutation(ExtraCrops.KryptonBerry, CropsNHCrops.OilBerry, CropsNHCrops.SpaceFlower).machineOnly()
            .register();

        // The ionising end of the chemistry.
        new CropMutation(ExtraCrops.RadonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Glowshroom).machineOnly()
            .register();
        new CropMutation(ExtraCrops.NeonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Cinderpearl).machineOnly()
            .register();
        new CropMutation(ExtraCrops.XenonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Shimmerleaf).machineOnly()
            .register();

        // The synthetic one.
        new CropMutation(ExtraCrops.OganessonBerry, CropsNHCrops.OilBerry, CropsNHCrops.Transformium).machineOnly()
            .register();
    }
}
