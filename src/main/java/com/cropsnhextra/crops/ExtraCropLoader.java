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
        // Must run before the loop below so the dynamically registered aspect crops are part of ExtraCrops.all().
        ExtraAspectCropLoader.init();

        for (ExtraCropCard crop : ExtraCrops.all()) {
            CropRegistry.instance.register(crop);
        }

        registered = true;

        // Logged at info rather than debug: this line is the only cheap way for a user (or a bug report) to confirm
        // that every crop below actually made it into the registry, since CropsNH's debug flag is off by default and
        // CropRegistry.register is silent on success.
        LogHelper.info(
            "Registered " + ExtraCrops.all()
                .size() + " extra crops under " + ExtraReference.MOD_ID
                + ": "
                + CropRegistry.instance.getAllInRegistrationOrder()
                    .stream()
                    .map(ICropCard::getId)
                    .filter(id -> id.startsWith(ExtraReference.MOD_ID + ":"))
                    .collect(java.util.stream.Collectors.joining(", ")));
    }
}
