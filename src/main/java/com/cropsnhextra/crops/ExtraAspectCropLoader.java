package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.berries.CropAspectBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariant;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.reference.ExtraReference;
import com.cropsnhextra.utility.ThaumcraftCompat;
import com.gtnewhorizon.cropsnh.items.produce.ItemMaterialLeaf;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

/**
 * Registers one aspect berry crop for every aspect present in Thaumcraft's runtime registry.
 *
 * <p>
 * Everything here is gated on Thaumcraft being installed: without it {@link #init()} does nothing and the addon keeps
 * its usual crop list. When Thaumcraft is present the aspect list is read after all mods have initialised, so aspects
 * added by addons and cross-mod integrations (Forbidden Magic, GregTech, Thaumic Boots, Avaritia, ...) are included
 * automatically. Each berry is tagged with one point of its aspect, which is what makes the Thaumometer show the aspect
 * and the Alchemical Furnace burn the berry into one essentia.
 */
public final class ExtraAspectCropLoader {

    private static final List<ExtraCropCard> crops = new ArrayList<>();
    private static final Map<String, ExtraCropCard> cropsByTag = new LinkedHashMap<>();
    private static final String UNKNOWN_TEXTURE_ID = "aspectUnknown";

    private static boolean initialised = false;

    private ExtraAspectCropLoader() {}

    public static void init() {
        if (initialised) return;
        initialised = true;
        crops.clear();
        cropsByTag.clear();
        if (!ThaumcraftCompat.isAvailable()) return;

        int index = 0;
        for (String tag : ThaumcraftCompat.getAspectTags()) {
            Object aspect = ThaumcraftCompat.getAspect(tag);
            if (aspect == null) continue;
            String id = aspectCropId(tag);
            ExtraMaterialLeafVariant variant = new ExtraMaterialLeafVariant(
                ExtraMaterialLeafVariants.FIRST_ASPECT_ID + index,
                id,
                "aspect");
            ItemMaterialLeaf.registerVariant(variant);
            CropAspectBerry crop = new CropAspectBerry(
                id,
                variant,
                tag,
                ThaumcraftCompat.getAspectComponentTags(aspect),
                ThaumcraftCompat.getAspectColor(aspect),
                texturePathFor(id));
            crops.add(crop);
            cropsByTag.put(tag, crop);
            ItemStack berry = variant.get(1);
            if (!ThaumcraftCompat.registerObjectTag(berry, aspect, 1)) {
                LogHelper.warn("Failed to register the Thaumcraft object tag for aspect berry " + id);
            }
            index++;
        }
        LogHelper.info("Registered " + crops.size() + " Thaumcraft aspect crops");
    }

    /** Every aspect crop, in the order the aspect registry reported them. */
    public static List<ExtraCropCard> all() {
        return crops;
    }

    /** The aspect crop for {@code tag}, or null when Thaumcraft is absent or the aspect is unknown. */
    public static ExtraCropCard getByTag(String tag) {
        return cropsByTag.get(tag);
    }

    /** The crop id for an aspect tag, e.g. {@code aer -> aspectAer}. */
    public static String aspectCropId(String tag) {
        if (tag == null || tag.isEmpty()) return "aspect";
        return "aspect" + Character.toUpperCase(tag.charAt(0)) + tag.substring(1);
    }

    private static String texturePathFor(String id) {
        String resource = "/assets/" + ExtraReference.MOD_ID + "/textures/blocks/crops/" + id + "/1.png";
        if (ExtraAspectCropLoader.class.getResource(resource) != null) {
            return ExtraReference.MOD_ID + ":crops/" + id + "/";
        }
        return ExtraReference.MOD_ID + ":crops/" + UNKNOWN_TEXTURE_ID + "/";
    }
}
