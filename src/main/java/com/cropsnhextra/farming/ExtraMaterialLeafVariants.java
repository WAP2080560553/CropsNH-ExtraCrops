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
 *
 * <p>
 * The order of the declarations below is the order of the meta ids, and both are frozen once a version ships: the id is
 * what ends up in every existing world's item stacks, so appending is the only allowed edit. New berries therefore go
 * at the end of the list, never in the middle.
 */
public final class ExtraMaterialLeafVariants {

    private ExtraMaterialLeafVariants() {}

    /** Meta id of the first variant this addon owns. */
    private static final int FIRST_ID = 35;

    // spotless:off
    // The first three are the gases of the original release; everything after them was appended later.
    public static final ExtraMaterialLeafVariant oxygenBerry     = new ExtraMaterialLeafVariant(FIRST_ID,      "oxygenBerry",     "oxygen");
    public static final ExtraMaterialLeafVariant hydrogenBerry   = new ExtraMaterialLeafVariant(FIRST_ID + 1,  "hydrogenBerry",   "hydrogen");
    public static final ExtraMaterialLeafVariant chlorineBerry   = new ExtraMaterialLeafVariant(FIRST_ID + 2,  "chlorineBerry",   "chlorine");

    public static final ExtraMaterialLeafVariant naturalGasBerry = new ExtraMaterialLeafVariant(FIRST_ID + 3,  "naturalGasBerry", "naturalGas");
    public static final ExtraMaterialLeafVariant benzeneBerry    = new ExtraMaterialLeafVariant(FIRST_ID + 4,  "benzeneBerry",    "benzene");
    public static final ExtraMaterialLeafVariant nitrogenBerry   = new ExtraMaterialLeafVariant(FIRST_ID + 5,  "nitrogenBerry",   "nitrogen");
    public static final ExtraMaterialLeafVariant heliumBerry     = new ExtraMaterialLeafVariant(FIRST_ID + 6,  "heliumBerry",     "helium");
    public static final ExtraMaterialLeafVariant argonBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 7,  "argonBerry",      "argon");
    public static final ExtraMaterialLeafVariant radonBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 8,  "radonBerry",      "radon");
    public static final ExtraMaterialLeafVariant neonBerry       = new ExtraMaterialLeafVariant(FIRST_ID + 9,  "neonBerry",       "neon");
    public static final ExtraMaterialLeafVariant kryptonBerry    = new ExtraMaterialLeafVariant(FIRST_ID + 10, "kryptonBerry",    "krypton");
    public static final ExtraMaterialLeafVariant xenonBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 11, "xenonBerry",      "xenon");
    public static final ExtraMaterialLeafVariant oganessonBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 12, "oganessonBerry",  "oganesson");

    // The two refinery fuels were added after the gases. They are appended here rather than grouped with the other
    // fuel gases above because the meta id order is frozen: inserting them next to natural gas and benzene would
    // renumber every berry after them and turn existing players' stored berries into the wrong item.
    public static final ExtraMaterialLeafVariant lightFuelBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 13, "lightFuelBerry",  "lightFuel");
    public static final ExtraMaterialLeafVariant heavyFuelBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 14, "heavyFuelBerry",  "heavyFuel");

    // The eight chemical berries were appended after the fuel berries. Their meta ids continue at 50, and they
    // are frozen here for the same reason as the entries above.
    public static final ExtraMaterialLeafVariant dieselBerry          = new ExtraMaterialLeafVariant(FIRST_ID + 15, "dieselBerry",          "diesel");
    public static final ExtraMaterialLeafVariant nitricAcidBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 16, "nitricAcidBerry",      "nitricAcid");
    public static final ExtraMaterialLeafVariant aceticAcidBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 17, "aceticAcidBerry",      "aceticAcid");
    public static final ExtraMaterialLeafVariant hydricSulfideBerry   = new ExtraMaterialLeafVariant(FIRST_ID + 18, "hydricSulfideBerry",   "hydricSulfide");
    public static final ExtraMaterialLeafVariant sulfuricAcidBerry    = new ExtraMaterialLeafVariant(FIRST_ID + 19, "sulfuricAcidBerry",    "sulfuricAcid");
    public static final ExtraMaterialLeafVariant ethenoneBerry        = new ExtraMaterialLeafVariant(FIRST_ID + 20, "ethenoneBerry",        "ethenone");
    public static final ExtraMaterialLeafVariant tetranitromethaneBerry = new ExtraMaterialLeafVariant(FIRST_ID + 21, "tetranitromethaneBerry", "tetranitromethane");
    public static final ExtraMaterialLeafVariant highCetaneDieselBerry = new ExtraMaterialLeafVariant(FIRST_ID + 22, "highCetaneDieselBerry", "nitroFuel");

    // The combustion promoter was appended after the chemical berries; its meta id continues at 58.
    public static final ExtraMaterialLeafVariant combustionPromoterBerry = new ExtraMaterialLeafVariant(FIRST_ID + 23, "combustionPromoterBerry", "combustionPromoter");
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

        ItemMaterialLeaf.registerVariant(naturalGasBerry);
        ItemMaterialLeaf.registerVariant(benzeneBerry);
        ItemMaterialLeaf.registerVariant(nitrogenBerry);
        ItemMaterialLeaf.registerVariant(heliumBerry);
        ItemMaterialLeaf.registerVariant(argonBerry);
        ItemMaterialLeaf.registerVariant(radonBerry);
        ItemMaterialLeaf.registerVariant(neonBerry);
        ItemMaterialLeaf.registerVariant(kryptonBerry);
        ItemMaterialLeaf.registerVariant(xenonBerry);
        ItemMaterialLeaf.registerVariant(oganessonBerry);

        ItemMaterialLeaf.registerVariant(lightFuelBerry);
        ItemMaterialLeaf.registerVariant(heavyFuelBerry);

        ItemMaterialLeaf.registerVariant(dieselBerry);
        ItemMaterialLeaf.registerVariant(nitricAcidBerry);
        ItemMaterialLeaf.registerVariant(aceticAcidBerry);
        ItemMaterialLeaf.registerVariant(hydricSulfideBerry);
        ItemMaterialLeaf.registerVariant(sulfuricAcidBerry);
        ItemMaterialLeaf.registerVariant(ethenoneBerry);
        ItemMaterialLeaf.registerVariant(tetranitromethaneBerry);
        ItemMaterialLeaf.registerVariant(highCetaneDieselBerry);
        ItemMaterialLeaf.registerVariant(combustionPromoterBerry);
    }
}
