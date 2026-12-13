package com.cropsnhextra.farming;

import com.gtnewhorizon.cropsnh.items.produce.ItemMaterialLeaf;

/**
 * The material leaf variants this addon adds to CropsNH's shared {@code materialLeaf} item.
 *
 * <p>
 * CropsNH spends meta ids 0 through 34 on its own leaves ({@code MaterialLeafLoader}), so this addon starts at 35. The
 * ids are appended to a single item, which means a stack looks exactly like any other CropsNH berry and can be used
 * wherever the base mod accepts one; only the icon, the name and the tooltip differ.
 *
 * <p>
 * Registration has to happen before any crop is constructed, because the crops build their drop table from
 * {@link #oxygenBerry} and friends. {@code ItemMaterialLeaf.registerVariant} only fills a lookup map, so it is safe to
 * call from {@code postInit}; the icons are stitched later, when the client reloads resources.
 */
public final class ExtraMaterialLeafVariants {

    private ExtraMaterialLeafVariants() {}

    /** Meta id of the first variant this addon owns. */
    private static final int FIRST_ID = 35;

    // spotless:off
    public static final ExtraMaterialLeafVariant oxygenBerry   = new ExtraMaterialLeafVariant(FIRST_ID,     "oxygenBerry",   "oxygen");
    public static final ExtraMaterialLeafVariant hydrogenBerry = new ExtraMaterialLeafVariant(FIRST_ID + 1, "hydrogenBerry", "hydrogen");
    public static final ExtraMaterialLeafVariant chlorineBerry = new ExtraMaterialLeafVariant(FIRST_ID + 2, "chlorineBerry", "chlorine");
    // spotless:on

    /**
     * Hands every variant above to the base mod's item.
     *
     * <p>
     * {@code registerVariant} throws if an id is already taken, which is the behaviour we want: if a future CropsNH
     * release grows past meta 34 the addon should fail loudly during startup rather than silently overwrite a base mod
     * berry.
     */
    public static void register() {
        ItemMaterialLeaf.registerVariant(oxygenBerry);
        ItemMaterialLeaf.registerVariant(hydrogenBerry);
        ItemMaterialLeaf.registerVariant(chlorineBerry);
    }
}
