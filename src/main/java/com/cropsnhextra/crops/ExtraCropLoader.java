package com.cropsnhextra.crops;

import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.reference.ExtraReference;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

/**
 * Registers this addon's crops with CropsNH's registry.
 *
 * <p>
 * Runs from {@code FMLPostInitializationEvent}, after CropsNH's own {@code CropLoader}, which is what the
 * {@code required-after:cropsnh} dependency guarantees. That ordering matters for two reasons: CropsNH's
 * {@code SubSoilRequirementLoader} has to have filled in the base mod sub-soils this addon reuses, and the crop stick
 * block only walks the registry while stitching its texture atlas, so a crop registered during {@code postInit} still
 * gets its sprites bound.
 *
 * <p>
 * {@code CropRegistry.register} itself registers the seed under the {@code listAllSeed} ore dictionary and assigns the
 * numeric id used for NBT persistence, so nothing else has to be done per crop here.
 */
public final class ExtraCropLoader {

    private ExtraCropLoader() {}

    /** Number of crops registered below, kept as a constant so the log line cannot drift from the list. */
    private static final int CROP_COUNT = 28;

    /**
     * Set once {@link #postInit()} has run.
     *
     * <p>
     * The client stitches its block atlas at least once before {@code postInit} (the early resource reload during
     * startup), and the sprite check in {@code ClientProxy} would otherwise report an empty registry as a packaging
     * error on every launch. Anything that walks this addon's crops from a texture event has to wait for this flag.
     */
    private static boolean registered = false;

    public static boolean isRegistered() {
        return registered;
    }

    public static void postInit() {
        // The berry crops build their drop table out of the material leaf variants, so those have to exist first.
        ExtraMaterialLeafVariants.register();
        ExtraCrops.init();

        register(ExtraCrops.Amethyst);
        register(ExtraCrops.Topaz);
        register(ExtraCrops.Opal);
        register(ExtraCrops.Jade);
        register(ExtraCrops.Amber);
        register(ExtraCrops.BlueTopaz);
        register(ExtraCrops.Grossular);

        register(ExtraCrops.Borax);
        register(ExtraCrops.Cryolite);
        register(ExtraCrops.Spodumene);
        register(ExtraCrops.Lepidolite);
        register(ExtraCrops.Zeolite);
        register(ExtraCrops.Talc);

        register(ExtraCrops.Chrome);
        register(ExtraCrops.Magnesium);

        register(ExtraCrops.OxygenBerry);
        register(ExtraCrops.HydrogenBerry);
        register(ExtraCrops.ChlorineBerry);
        register(ExtraCrops.NaturalGasBerry);
        register(ExtraCrops.BenzeneBerry);
        register(ExtraCrops.NitrogenBerry);
        register(ExtraCrops.HeliumBerry);
        register(ExtraCrops.ArgonBerry);
        register(ExtraCrops.RadonBerry);
        register(ExtraCrops.NeonBerry);
        register(ExtraCrops.KryptonBerry);
        register(ExtraCrops.XenonBerry);
        register(ExtraCrops.OganessonBerry);

        registered = true;

        // Logged at info rather than debug: this line is the only cheap way for a user (or a bug report) to confirm
        // that every crop below actually made it into the registry, since CropsNH's debug flag is off by default and
        // CropRegistry.register is silent on success.
        LogHelper.info(
            "Registered " + CROP_COUNT + " extra crops under " + ExtraReference.MOD_ID
                + ": "
                + CropRegistry.instance.getAllInRegistrationOrder()
                    .stream()
                    .map(ICropCard::getId)
                    .filter(id -> id.startsWith(ExtraReference.MOD_ID + ":"))
                    .collect(java.util.stream.Collectors.joining(", ")));
    }

    private static void register(ICropCard crop) {
        CropRegistry.instance.register(crop);
    }
}
