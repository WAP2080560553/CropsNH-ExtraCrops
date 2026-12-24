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

    /**
     * Meta id of the first Thaumcraft aspect berry variant. Those variants are registered dynamically by
     * {@link com.cropsnhextra.crops.ExtraAspectCropLoader} only when Thaumcraft is installed, so their ids start right
     * after the last static variant and are handed out in aspect registry order.
     */
    public static final int FIRST_ASPECT_ID = FIRST_ID + 94;

    /**
     * Meta id of the first static variant appended after the Thaumcraft aspect range. The aspect berries are handed
     * out dynamically starting at {@link #FIRST_ASPECT_ID}, so later static variants leave 128 ids of headroom for
     * them to avoid colliding with installed aspect addons.
     */
    public static final int FIRST_AFTER_ASPECT_ID = FIRST_ASPECT_ID + 128;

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

    // Material leaves dropped by the solid crops. They start at meta 59, right after the berry variants, and are
    // frozen here for the same reason: appending is the only allowed edit. A harvest gives four leaves and one leaf
    // centrifuges into nine dust of the same material.
    public static final ExtraMaterialLeafVariant chromeLeaf     = new ExtraMaterialLeafVariant(FIRST_ID + 24, "chromeLeaf",     "chrome");
    public static final ExtraMaterialLeafVariant magnesiumLeaf  = new ExtraMaterialLeafVariant(FIRST_ID + 25, "magnesiumLeaf",  "magnesium");
    public static final ExtraMaterialLeafVariant grossularLeaf  = new ExtraMaterialLeafVariant(FIRST_ID + 26, "grossularLeaf",  "grossular");
    public static final ExtraMaterialLeafVariant amethystLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 27, "amethystLeaf",   "amethyst");
    public static final ExtraMaterialLeafVariant topazLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 28, "topazLeaf",      "topaz");
    public static final ExtraMaterialLeafVariant opalLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 29, "opalLeaf",       "opal");
    public static final ExtraMaterialLeafVariant jadeLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 30, "jadeLeaf",       "jade");
    public static final ExtraMaterialLeafVariant amberLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 31, "amberLeaf",      "amber");
    public static final ExtraMaterialLeafVariant blueTopazLeaf  = new ExtraMaterialLeafVariant(FIRST_ID + 32, "blueTopazLeaf",  "blueTopaz");
    public static final ExtraMaterialLeafVariant boraxLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 33, "boraxLeaf",      "borax");
    public static final ExtraMaterialLeafVariant cryoliteLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 34, "cryoliteLeaf",   "cryolite");
    public static final ExtraMaterialLeafVariant spodumeneLeaf  = new ExtraMaterialLeafVariant(FIRST_ID + 35, "spodumeneLeaf",  "spodumene");
    public static final ExtraMaterialLeafVariant lepidoliteLeaf = new ExtraMaterialLeafVariant(FIRST_ID + 36, "lepidoliteLeaf", "lepidolite");
    public static final ExtraMaterialLeafVariant zeoliteLeaf    = new ExtraMaterialLeafVariant(FIRST_ID + 37, "zeoliteLeaf",    "zeolite");
    public static final ExtraMaterialLeafVariant talcLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 38, "talcLeaf",       "talc");

    // The bee themed crops. honeyBerry is a berry variant; the five leaves belong to the certus quartz, firestone,
    // fluix, dark steel and stainless steel crops. Their meta ids continue at 74.
    public static final ExtraMaterialLeafVariant honeyBerry         = new ExtraMaterialLeafVariant(FIRST_ID + 39, "honeyBerry",         "honey");
    public static final ExtraMaterialLeafVariant certusQuartzLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 40, "certusQuartzLeaf",   "certusQuartz");
    public static final ExtraMaterialLeafVariant firestoneLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 41, "firestoneLeaf",      "firestone");
    public static final ExtraMaterialLeafVariant fluixLeaf          = new ExtraMaterialLeafVariant(FIRST_ID + 42, "fluixLeaf",          "fluix");
    public static final ExtraMaterialLeafVariant darkSteelLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 43, "darkSteelLeaf",      "darkSteel");
    public static final ExtraMaterialLeafVariant stainlessSteelLeaf = new ExtraMaterialLeafVariant(FIRST_ID + 44, "stainlessSteelLeaf", "stainlessSteel");

    // The 0.0.14 voltage crops. fluorineBerry is a berry variant; the remaining fourteen are the material
    // leaves of the HV~IV solid crops. Their meta ids continue at 80, right after the stainless steel leaf.
    public static final ExtraMaterialLeafVariant fluorineBerry      = new ExtraMaterialLeafVariant(FIRST_ID + 45, "fluorineBerry",      "fluorine");
    public static final ExtraMaterialLeafVariant pyrotheumLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 46, "pyrotheumLeaf",      "pyrotheum");
    public static final ExtraMaterialLeafVariant cryotheumLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 47, "cryotheumLeaf",      "cryotheum");
    public static final ExtraMaterialLeafVariant energeticAlloyLeaf = new ExtraMaterialLeafVariant(FIRST_ID + 48, "energeticAlloyLeaf", "energeticAlloy");
    public static final ExtraMaterialLeafVariant vibrantAlloyLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 49, "vibrantAlloyLeaf",   "vibrantAlloy");
    public static final ExtraMaterialLeafVariant neodymiumLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 50, "neodymiumLeaf",      "neodymium");
    public static final ExtraMaterialLeafVariant uraniumLeaf        = new ExtraMaterialLeafVariant(FIRST_ID + 51, "uraniumLeaf",        "uranium");
    public static final ExtraMaterialLeafVariant plutoniumLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 52, "plutoniumLeaf",      "plutonium");
    public static final ExtraMaterialLeafVariant thoriumLeaf        = new ExtraMaterialLeafVariant(FIRST_ID + 53, "thoriumLeaf",        "thorium");
    public static final ExtraMaterialLeafVariant indiumLeaf         = new ExtraMaterialLeafVariant(FIRST_ID + 54, "indiumLeaf",         "indium");
    public static final ExtraMaterialLeafVariant sunnariumLeaf      = new ExtraMaterialLeafVariant(FIRST_ID + 55, "sunnariumLeaf",      "sunnarium");
    public static final ExtraMaterialLeafVariant enderiumLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 56, "enderiumLeaf",       "enderium");
    public static final ExtraMaterialLeafVariant bedrockiumLeaf     = new ExtraMaterialLeafVariant(FIRST_ID + 57, "bedrockiumLeaf",     "bedrockium");
    public static final ExtraMaterialLeafVariant naquadahLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 58, "naquadahLeaf",       "naquadah");
    public static final ExtraMaterialLeafVariant quantiumLeaf       = new ExtraMaterialLeafVariant(FIRST_ID + 59, "quantiumLeaf",       "quantium");

    // The 0.0.15 LuV~UEV crops. dragonBloodBerry is a berry variant; the remaining twelve are the material
    // leaves of the endgame solid crops. Their meta ids continue at 95, right after the quantium leaf.
    public static final ExtraMaterialLeafVariant dragonBloodBerry       = new ExtraMaterialLeafVariant(FIRST_ID + 60, "dragonBloodBerry",       "dragonBlood");
    public static final ExtraMaterialLeafVariant rareEarthLeaf          = new ExtraMaterialLeafVariant(FIRST_ID + 61, "rareEarthLeaf",          "rareEarth");
    public static final ExtraMaterialLeafVariant europiumLeaf           = new ExtraMaterialLeafVariant(FIRST_ID + 62, "europiumLeaf",           "europium");
    public static final ExtraMaterialLeafVariant triniumLeaf            = new ExtraMaterialLeafVariant(FIRST_ID + 63, "triniumLeaf",            "trinium");
    public static final ExtraMaterialLeafVariant oriharukonLeaf         = new ExtraMaterialLeafVariant(FIRST_ID + 64, "oriharukonLeaf",         "oriharukon");
    public static final ExtraMaterialLeafVariant lutetiumLeaf           = new ExtraMaterialLeafVariant(FIRST_ID + 65, "lutetiumLeaf",           "lutetium");
    public static final ExtraMaterialLeafVariant americiumLeaf          = new ExtraMaterialLeafVariant(FIRST_ID + 66, "americiumLeaf",          "americium");
    public static final ExtraMaterialLeafVariant naquadriaLeaf          = new ExtraMaterialLeafVariant(FIRST_ID + 67, "naquadriaLeaf",          "naquadria");
    public static final ExtraMaterialLeafVariant neutroniumLeaf         = new ExtraMaterialLeafVariant(FIRST_ID + 68, "neutroniumLeaf",         "neutronium");
    public static final ExtraMaterialLeafVariant cosmicNeutroniumLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 69, "cosmicNeutroniumLeaf",   "cosmicNeutronium");
    public static final ExtraMaterialLeafVariant kevlarLeaf             = new ExtraMaterialLeafVariant(FIRST_ID + 70, "kevlarLeaf",             "kevlar");
    public static final ExtraMaterialLeafVariant infinityCatalystLeaf   = new ExtraMaterialLeafVariant(FIRST_ID + 71, "infinityCatalystLeaf",   "infinityCatalyst");
    public static final ExtraMaterialLeafVariant infinityLeaf           = new ExtraMaterialLeafVariant(FIRST_ID + 72, "infinityLeaf",           "infinity");

    // The 0.0.19 battery berries. One berry variant per voltage tier (LV..MAX), appended after the infinity leaf; their
    // meta ids continue at 109 (meta 108 was the ULV battery berry, retired in 0.0.21). They are the harvest product of
    // the battery berry crops and are frozen here for the same reason: appending is the only allowed edit.
    public static final ExtraMaterialLeafVariant lvBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 74, "lvBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant mvBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 75, "mvBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant hvBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 76, "hvBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant evBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 77, "evBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant ivBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 78, "ivBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant luvBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 79, "luvBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant zpmBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 80, "zpmBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant uvBatteryBerry  = new ExtraMaterialLeafVariant(FIRST_ID + 81, "uvBatteryBerry",  "batteryBerry");
    public static final ExtraMaterialLeafVariant uhvBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 82, "uhvBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant uevBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 83, "uevBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant uivBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 84, "uivBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant umvBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 85, "umvBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant uxvBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 86, "uxvBatteryBerry", "batteryBerry");
    public static final ExtraMaterialLeafVariant maxBatteryBerry = new ExtraMaterialLeafVariant(FIRST_ID + 87, "maxBatteryBerry", "batteryBerry");
    // The 0.3.0 naquadah fuel berries. One variant per fuel grade (Mk-I .. Mk-VI), appended after the battery
    // berries; their meta ids continue at 123 and are frozen here for the same reason: appending is the only
    // allowed edit.
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkI   = new ExtraMaterialLeafVariant(FIRST_ID + 88, "naquadahFuelBerryMkI",   "naquadahFuel");
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkII  = new ExtraMaterialLeafVariant(FIRST_ID + 89, "naquadahFuelBerryMkII",  "naquadahFuel");
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkIII = new ExtraMaterialLeafVariant(FIRST_ID + 90, "naquadahFuelBerryMkIII", "naquadahFuel");
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkIV  = new ExtraMaterialLeafVariant(FIRST_ID + 91, "naquadahFuelBerryMkIV",  "naquadahFuel");
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkV   = new ExtraMaterialLeafVariant(FIRST_ID + 92, "naquadahFuelBerryMkV",   "naquadahFuel");
    public static final ExtraMaterialLeafVariant naquadahFuelBerryMkVI  = new ExtraMaterialLeafVariant(FIRST_ID + 93, "naquadahFuelBerryMkVI",  "naquadahFuel");
    // The 0.3.5 high octane gasoline berry, placed after the dynamic aspect range.
    public static final ExtraMaterialLeafVariant highOctaneGasolineBerry = new ExtraMaterialLeafVariant(FIRST_AFTER_ASPECT_ID, "highOctaneGasolineBerry", "highOctaneGasoline");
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

        // The material leaves of the solid crops.
        ItemMaterialLeaf.registerVariant(chromeLeaf);
        ItemMaterialLeaf.registerVariant(magnesiumLeaf);
        ItemMaterialLeaf.registerVariant(grossularLeaf);
        ItemMaterialLeaf.registerVariant(amethystLeaf);
        ItemMaterialLeaf.registerVariant(topazLeaf);
        ItemMaterialLeaf.registerVariant(opalLeaf);
        ItemMaterialLeaf.registerVariant(jadeLeaf);
        ItemMaterialLeaf.registerVariant(amberLeaf);
        ItemMaterialLeaf.registerVariant(blueTopazLeaf);
        ItemMaterialLeaf.registerVariant(boraxLeaf);
        ItemMaterialLeaf.registerVariant(cryoliteLeaf);
        ItemMaterialLeaf.registerVariant(spodumeneLeaf);
        ItemMaterialLeaf.registerVariant(lepidoliteLeaf);
        ItemMaterialLeaf.registerVariant(zeoliteLeaf);
        ItemMaterialLeaf.registerVariant(talcLeaf);

        // The bee themed crops.
        ItemMaterialLeaf.registerVariant(honeyBerry);
        ItemMaterialLeaf.registerVariant(certusQuartzLeaf);
        ItemMaterialLeaf.registerVariant(firestoneLeaf);
        ItemMaterialLeaf.registerVariant(fluixLeaf);
        ItemMaterialLeaf.registerVariant(darkSteelLeaf);
        ItemMaterialLeaf.registerVariant(stainlessSteelLeaf);

        // The 0.0.14 voltage crops.
        ItemMaterialLeaf.registerVariant(fluorineBerry);
        ItemMaterialLeaf.registerVariant(pyrotheumLeaf);
        ItemMaterialLeaf.registerVariant(cryotheumLeaf);
        ItemMaterialLeaf.registerVariant(energeticAlloyLeaf);
        ItemMaterialLeaf.registerVariant(vibrantAlloyLeaf);
        ItemMaterialLeaf.registerVariant(neodymiumLeaf);
        ItemMaterialLeaf.registerVariant(uraniumLeaf);
        ItemMaterialLeaf.registerVariant(plutoniumLeaf);
        ItemMaterialLeaf.registerVariant(thoriumLeaf);
        ItemMaterialLeaf.registerVariant(indiumLeaf);
        ItemMaterialLeaf.registerVariant(sunnariumLeaf);
        ItemMaterialLeaf.registerVariant(enderiumLeaf);
        ItemMaterialLeaf.registerVariant(bedrockiumLeaf);
        ItemMaterialLeaf.registerVariant(naquadahLeaf);
        ItemMaterialLeaf.registerVariant(quantiumLeaf);

        // The 0.0.15 LuV~UEV crops.
        ItemMaterialLeaf.registerVariant(dragonBloodBerry);
        ItemMaterialLeaf.registerVariant(rareEarthLeaf);
        ItemMaterialLeaf.registerVariant(europiumLeaf);
        ItemMaterialLeaf.registerVariant(triniumLeaf);
        ItemMaterialLeaf.registerVariant(oriharukonLeaf);
        ItemMaterialLeaf.registerVariant(lutetiumLeaf);
        ItemMaterialLeaf.registerVariant(americiumLeaf);
        ItemMaterialLeaf.registerVariant(naquadriaLeaf);
        ItemMaterialLeaf.registerVariant(neutroniumLeaf);
        ItemMaterialLeaf.registerVariant(cosmicNeutroniumLeaf);
        ItemMaterialLeaf.registerVariant(kevlarLeaf);
        ItemMaterialLeaf.registerVariant(infinityCatalystLeaf);
        ItemMaterialLeaf.registerVariant(infinityLeaf);

        // The 0.0.19 battery berries.
        ItemMaterialLeaf.registerVariant(lvBatteryBerry);
        ItemMaterialLeaf.registerVariant(mvBatteryBerry);
        ItemMaterialLeaf.registerVariant(hvBatteryBerry);
        ItemMaterialLeaf.registerVariant(evBatteryBerry);
        ItemMaterialLeaf.registerVariant(ivBatteryBerry);
        ItemMaterialLeaf.registerVariant(luvBatteryBerry);
        ItemMaterialLeaf.registerVariant(zpmBatteryBerry);
        ItemMaterialLeaf.registerVariant(uvBatteryBerry);
        ItemMaterialLeaf.registerVariant(uhvBatteryBerry);
        ItemMaterialLeaf.registerVariant(uevBatteryBerry);
        ItemMaterialLeaf.registerVariant(uivBatteryBerry);
        ItemMaterialLeaf.registerVariant(umvBatteryBerry);
        ItemMaterialLeaf.registerVariant(uxvBatteryBerry);
        ItemMaterialLeaf.registerVariant(maxBatteryBerry);

        // The 0.3.0 naquadah fuel berries.
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkI);
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkII);
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkIII);
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkIV);
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkV);
        ItemMaterialLeaf.registerVariant(naquadahFuelBerryMkVI);

        // The 0.3.5 high octane gasoline berry.
        ItemMaterialLeaf.registerVariant(highOctaneGasolineBerry);
    }
}
