package com.cropsnhextra.crops;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

import com.cropsnhextra.crops.abstracts.CropCircuitBoard;
import com.cropsnhextra.crops.bee.CropBeeswax;
import com.cropsnhextra.crops.bee.CropEnchantingDrops;
import com.cropsnhextra.crops.bee.CropPollen;
import com.cropsnhextra.crops.bee.CropPropolis;
import com.cropsnhextra.crops.bee.CropRoyalJelly;
import com.cropsnhextra.crops.bee.CropRubber;
import com.cropsnhextra.crops.bee.CropSalisMundus;
import com.cropsnhextra.crops.bee.CropSilk;
import com.cropsnhextra.crops.bee.CropThaumicShards;
import com.cropsnhextra.crops.berries.CropArgonBerry;
import com.cropsnhextra.crops.berries.CropAceticAcidBerry;
import com.cropsnhextra.crops.berries.CropBenzeneBerry;
import com.cropsnhextra.crops.berries.CropEVBatteryBerry;
import com.cropsnhextra.crops.berries.CropHVBatteryBerry;
import com.cropsnhextra.crops.berries.CropIVBatteryBerry;
import com.cropsnhextra.crops.berries.CropLVBatteryBerry;
import com.cropsnhextra.crops.berries.CropLuVBatteryBerry;
import com.cropsnhextra.crops.berries.CropMAXBatteryBerry;
import com.cropsnhextra.crops.berries.CropMVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUEVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUHVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUIVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUMVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUVBatteryBerry;
import com.cropsnhextra.crops.berries.CropUXVBatteryBerry;
import com.cropsnhextra.crops.berries.CropZPMBatteryBerry;
import com.cropsnhextra.crops.berries.CropChlorineBerry;
import com.cropsnhextra.crops.berries.CropCombustionPromoterBerry;
import com.cropsnhextra.crops.berries.CropDieselBerry;
import com.cropsnhextra.crops.berries.CropDragonBloodBerry;
import com.cropsnhextra.crops.berries.CropEthenoneBerry;
import com.cropsnhextra.crops.berries.CropFluorineBerry;
import com.cropsnhextra.crops.berries.CropHeavyFuelBerry;
import com.cropsnhextra.crops.berries.CropHeliumBerry;
import com.cropsnhextra.crops.berries.CropBloodBerry;
import com.cropsnhextra.crops.berries.CropHighCetaneDieselBerry;
import com.cropsnhextra.crops.berries.CropHighOctaneGasolineBerry;
import com.cropsnhextra.crops.berries.CropLpBerry;
import com.cropsnhextra.crops.berries.CropHoneyBerry;
import com.cropsnhextra.crops.berries.CropHydrogenBerry;
import com.cropsnhextra.crops.berries.CropHydricSulfideBerry;
import com.cropsnhextra.crops.berries.CropKryptonBerry;
import com.cropsnhextra.crops.berries.CropLightFuelBerry;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkI;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkII;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkIII;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkIV;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkV;
import com.cropsnhextra.crops.berries.CropNaquadahFuelBerryMkVI;
import com.cropsnhextra.crops.berries.CropNaturalGasBerry;
import com.cropsnhextra.crops.berries.CropNeonBerry;
import com.cropsnhextra.crops.berries.CropNitricAcidBerry;
import com.cropsnhextra.crops.berries.CropNitrogenBerry;
import com.cropsnhextra.crops.berries.CropOganessonBerry;
import com.cropsnhextra.crops.berries.CropOxygenBerry;
import com.cropsnhextra.crops.berries.CropRadonBerry;
import com.cropsnhextra.crops.berries.CropSulfuricAcidBerry;
import com.cropsnhextra.crops.berries.CropTetranitromethaneBerry;
import com.cropsnhextra.crops.berries.CropXenonBerry;
import com.cropsnhextra.crops.gems.CropAmber;
import com.cropsnhextra.crops.gems.CropAmethyst;
import com.cropsnhextra.crops.gems.CropBlueTopaz;
import com.cropsnhextra.crops.gems.CropCertusQuartz;
import com.cropsnhextra.crops.gems.CropFluix;
import com.cropsnhextra.crops.gems.CropGrossular;
import com.cropsnhextra.crops.gems.CropJade;
import com.cropsnhextra.crops.gems.CropOpal;
import com.cropsnhextra.crops.gems.CropTopaz;
import com.cropsnhextra.crops.items.CropLapotron;
import com.cropsnhextra.crops.items.CropLargeBlackLotus;
import com.cropsnhextra.crops.minerals.CropAmericium;
import com.cropsnhextra.crops.minerals.CropBedrockium;
import com.cropsnhextra.crops.minerals.CropBorax;
import com.cropsnhextra.crops.minerals.CropChrome;
import com.cropsnhextra.crops.minerals.CropCosmicNeutronium;
import com.cropsnhextra.crops.minerals.CropCryolite;
import com.cropsnhextra.crops.minerals.CropCryotheum;
import com.cropsnhextra.crops.minerals.CropDarkSteel;
import com.cropsnhextra.crops.minerals.CropEnderium;
import com.cropsnhextra.crops.minerals.CropEnergeticAlloy;
import com.cropsnhextra.crops.minerals.CropEuropium;
import com.cropsnhextra.crops.minerals.CropFirestone;
import com.cropsnhextra.crops.minerals.CropIndium;
import com.cropsnhextra.crops.minerals.CropInfinity;
import com.cropsnhextra.crops.minerals.CropInfinityCatalyst;
import com.cropsnhextra.crops.minerals.CropKevlar;
import com.cropsnhextra.crops.minerals.CropLepidolite;
import com.cropsnhextra.crops.minerals.CropLutetium;
import com.cropsnhextra.crops.minerals.CropMagnesium;
import com.cropsnhextra.crops.minerals.CropNaquadah;
import com.cropsnhextra.crops.minerals.CropNaquadria;
import com.cropsnhextra.crops.minerals.CropNeodymium;
import com.cropsnhextra.crops.minerals.CropNeutronium;
import com.cropsnhextra.crops.minerals.CropOriharukon;
import com.cropsnhextra.crops.minerals.CropPlutonium;
import com.cropsnhextra.crops.minerals.CropPyrotheum;
import com.cropsnhextra.crops.minerals.CropQuantium;
import com.cropsnhextra.crops.minerals.CropRareEarth;
import com.cropsnhextra.crops.minerals.CropSpodumene;
import com.cropsnhextra.crops.minerals.CropStainlessSteel;
import com.cropsnhextra.crops.minerals.CropSunnarium;
import com.cropsnhextra.crops.minerals.CropTalc;
import com.cropsnhextra.crops.minerals.CropThorium;
import com.cropsnhextra.crops.minerals.CropTrinium;
import com.cropsnhextra.crops.minerals.CropUranium;
import com.cropsnhextra.crops.minerals.CropVibrantAlloy;
import com.cropsnhextra.crops.minerals.CropZeolite;
import com.cropsnhextra.crops.wheat.CropArcaneWheat;
import com.cropsnhextra.crops.wheat.CropAttunedWheat;
import com.cropsnhextra.crops.wheat.CropCharmedWheat;
import com.cropsnhextra.crops.wheat.CropEldritchWheat;
import com.cropsnhextra.crops.wheat.CropEmpoweringWheat;
import com.cropsnhextra.crops.wheat.CropEnchantedWheat;
import com.cropsnhextra.crops.wheat.CropEsotericWheat;
import com.cropsnhextra.crops.wheat.CropEtherealWheat;
import com.cropsnhextra.crops.wheat.CropInfernalWheat;
import com.cropsnhextra.crops.wheat.CropMysteriousWheat;
import com.cropsnhextra.crops.wheat.CropRejuvenatingWheat;
import com.cropsnhextra.crops.wheat.CropSupernaturalWheat;
import com.cropsnhextra.crops.wheat.CropVisWheat;
import com.gtnewhorizon.cropsnh.api.ICropCard;

import gregtech.api.enums.VoltageIndex;

import cpw.mods.fml.common.Loader;

/**
 * Holds one instance of every crop this addon registers.
 *
 * <p>
 * CropsNH exposes its own crops through {@code CropsNHCrops}, a class of public static fields that the mutation loader
 * reads when it wires up breeding chains. This addon needs the same thing for the same reason: mutations reference crop
 * instances directly, so they have to be reachable after registration rather than rebuilt from an id.
 *
 * <p>
 * The fields are deliberately non-final: they are assigned by {@link ExtraCropLoader} during {@code postInit}, and
 * anything that reads them before that point would see null. Nothing outside the loader and the mutation loader should
 * touch them.
 */
public final class ExtraCrops {

    private ExtraCrops() {}

    /**
     * Crops that stay registered and visible in NEI's crop pages but have no recipes.
     *
     * <p>
     * Membership here removes every machine recipe (seed generator, breeder, gene extractor and synthesizer) and both
     * ways of obtaining a seed (mutation pools and deterministic mutations), so a player cannot make these crops. The
     * crop cards themselves are still registered, which is what keeps them listed in NEI. Entries are keyed by object
     * identity on purpose: {@code CropCard} has no id-based {@code equals}.
     *
     * <p>
     * Keeping the list in one place makes re-enabling a crop later a one-line change: drop it from this set and its
     * recipes come back on the next launch.
     */
    private static final Set<ICropCard> NO_RECIPE_CROPS = Collections.newSetFromMap(new IdentityHashMap<>());

    // gems
    public static ExtraCropCard Amethyst;
    public static ExtraCropCard Topaz;
    public static ExtraCropCard Opal;
    public static ExtraCropCard Jade;
    public static ExtraCropCard Amber;
    public static ExtraCropCard BlueTopaz;
    public static ExtraCropCard Grossular;

    // industrial minerals
    public static ExtraCropCard Borax;
    public static ExtraCropCard Cryolite;
    public static ExtraCropCard Spodumene;
    public static ExtraCropCard Lepidolite;
    public static ExtraCropCard Zeolite;
    public static ExtraCropCard Talc;

    // metals that the base mod leaves unused
    public static ExtraCropCard Chrome;
    public static ExtraCropCard Magnesium;

    // gas berries, mirroring the base mod's oil berry
    public static ExtraCropCard OxygenBerry;
    public static ExtraCropCard HydrogenBerry;
    public static ExtraCropCard ChlorineBerry;
    public static ExtraCropCard NaturalGasBerry;
    public static ExtraCropCard BenzeneBerry;
    public static ExtraCropCard NitrogenBerry;
    public static ExtraCropCard HeliumBerry;
    public static ExtraCropCard ArgonBerry;
    public static ExtraCropCard RadonBerry;
    public static ExtraCropCard NeonBerry;
    public static ExtraCropCard KryptonBerry;
    public static ExtraCropCard XenonBerry;
    public static ExtraCropCard OganessonBerry;

    // the two refinery fuels, which are berries of a liquid rather than of a gas
    public static ExtraCropCard LightFuelBerry;
    public static ExtraCropCard HeavyFuelBerry;

    // the eight chemical berries built on the gas and fuel berries
    public static ExtraCropCard DieselBerry;
    public static ExtraCropCard NitricAcidBerry;
    public static ExtraCropCard AceticAcidBerry;
    public static ExtraCropCard HydricSulfideBerry;
    public static ExtraCropCard SulfuricAcidBerry;
    public static ExtraCropCard EthenoneBerry;
    public static ExtraCropCard TetranitromethaneBerry;
    public static ExtraCropCard HighCetaneDieselBerry;
    public static ExtraCropCard HighOctaneGasolineBerry;

    // the generator additive brewed from the gas berries
    public static ExtraCropCard CombustionPromoterBerry;

    // the bee themed crops: honey berry, the bee items and the five bee themed solids
    public static ExtraCropCard HoneyBerry;
    public static ExtraCropCard Beeswax;
    public static ExtraCropCard RoyalJelly;
    public static ExtraCropCard Pollen;
    public static ExtraCropCard Propolis;
    public static ExtraCropCard Silk;
    public static ExtraCropCard Rubber;
    public static ExtraCropCard CertusQuartz;
    public static ExtraCropCard Firestone;
    public static ExtraCropCard Fluix;
    public static ExtraCropCard DarkSteel;
    public static ExtraCropCard StainlessSteel;
    public static ExtraCropCard ThaumicShards;
    public static ExtraCropCard SalisMundus;
    public static ExtraCropCard EnchantingDrops;

    // the HV~IV crops (0.0.14): the fluorine berry, the two Thermal Expansion dusts, the Ender IO alloys
    // and the rare earth and nuclear metals
    public static ExtraCropCard FluorineBerry;
    public static ExtraCropCard Pyrotheum;
    public static ExtraCropCard Cryotheum;
    public static ExtraCropCard EnergeticAlloy;
    public static ExtraCropCard VibrantAlloy;
    public static ExtraCropCard Neodymium;
    public static ExtraCropCard Uranium;
    public static ExtraCropCard Plutonium;
    public static ExtraCropCard Thorium;
    public static ExtraCropCard Indium;
    public static ExtraCropCard Lapotron;
    public static ExtraCropCard LargeBlackLotus;
    public static ExtraCropCard BloodBerry;
    public static ExtraCropCard LpBerry;
    public static ExtraCropCard Sunnarium;
    public static ExtraCropCard Enderium;
    public static ExtraCropCard Bedrockium;
    public static ExtraCropCard Naquadah;
    public static ExtraCropCard Quantium;

    // the LuV~UEV crops (0.0.15): the rare earth and endgame metals and the dragon blood berry
    public static ExtraCropCard RareEarth;
    public static ExtraCropCard Europium;
    public static ExtraCropCard Trinium;
    public static ExtraCropCard Oriharukon;
    public static ExtraCropCard DragonBloodBerry;
    public static ExtraCropCard Lutetium;
    public static ExtraCropCard Americium;
    public static ExtraCropCard Naquadria;
    public static ExtraCropCard Neutronium;
    public static ExtraCropCard CosmicNeutronium;
    public static ExtraCropCard Kevlar;
    public static ExtraCropCard InfinityCatalyst;
    public static ExtraCropCard Infinity;

    // the Thaumcraft wheat crops (0.0.16): the twelve MagicBees species and the Empowering wheat
    public static ExtraCropCard AttunedWheat;
    public static ExtraCropCard EldritchWheat;
    public static ExtraCropCard EsotericWheat;
    public static ExtraCropCard MysteriousWheat;
    public static ExtraCropCard ArcaneWheat;
    public static ExtraCropCard CharmedWheat;
    public static ExtraCropCard EnchantedWheat;
    public static ExtraCropCard SupernaturalWheat;
    public static ExtraCropCard EtherealWheat;
    public static ExtraCropCard InfernalWheat;
    public static ExtraCropCard VisWheat;
    public static ExtraCropCard RejuvenatingWheat;
    public static ExtraCropCard EmpoweringWheat;

    // the battery berries (0.0.19): one crop per voltage tier (LV..MAX), plantable only on a GT battery buffer of the
    // same voltage tier
    public static ExtraCropCard LVBatteryBerry;
    public static ExtraCropCard MVBatteryBerry;
    public static ExtraCropCard HVBatteryBerry;
    public static ExtraCropCard EVBatteryBerry;
    public static ExtraCropCard IVBatteryBerry;
    public static ExtraCropCard LuVBatteryBerry;
    public static ExtraCropCard ZPMBatteryBerry;
    public static ExtraCropCard UVBatteryBerry;
    public static ExtraCropCard UHVBatteryBerry;
    public static ExtraCropCard UEVBatteryBerry;
    public static ExtraCropCard UIVBatteryBerry;
    public static ExtraCropCard UMVBatteryBerry;
    public static ExtraCropCard UXVBatteryBerry;
    public static ExtraCropCard MaxBatteryBerry;

    // the naquadah fuel berries (0.3.0): one crop per grade of GoodGenerator's naquadah-based fuel line (Mk-I .. Mk-VI)
    public static ExtraCropCard NaquadahFuelBerryMkI;
    public static ExtraCropCard NaquadahFuelBerryMkII;
    public static ExtraCropCard NaquadahFuelBerryMkIII;
    public static ExtraCropCard NaquadahFuelBerryMkIV;
    public static ExtraCropCard NaquadahFuelBerryMkV;
    public static ExtraCropCard NaquadahFuelBerryMkVI;

    // the circuit board crops (0.3.7): one per GregTech voltage tier, planted with a circuit board item
    public static ExtraCropCard CircuitBoardULV;
    public static ExtraCropCard CircuitBoardLV;
    public static ExtraCropCard CircuitBoardMV;
    public static ExtraCropCard CircuitBoardHV;
    public static ExtraCropCard CircuitBoardEV;
    public static ExtraCropCard CircuitBoardIV;
    public static ExtraCropCard CircuitBoardLuV;
    public static ExtraCropCard CircuitBoardZPM;
    public static ExtraCropCard CircuitBoardUV;
    public static ExtraCropCard CircuitBoardUHV;
    public static ExtraCropCard CircuitBoardUEV;
    public static ExtraCropCard CircuitBoardUIV;
    public static ExtraCropCard CircuitBoardUMV;
    public static ExtraCropCard CircuitBoardUXV;
    public static ExtraCropCard CircuitBoardMAX;

    /**
     * Instantiates every crop above.
     *
     * <p>
     * Only constructs them; registration is {@link ExtraCropLoader}'s job. Splitting the two keeps the mutation loader
     * able to reference {@code ExtraCrops.X} regardless of registration order.
     */
    public static void init() {
        Amethyst = new CropAmethyst();
        Topaz = new CropTopaz();
        Opal = new CropOpal();
        Jade = new CropJade();
        Amber = new CropAmber();
        BlueTopaz = new CropBlueTopaz();
        Grossular = new CropGrossular();

        Borax = new CropBorax();
        Cryolite = new CropCryolite();
        Spodumene = new CropSpodumene();
        Lepidolite = new CropLepidolite();
        Zeolite = new CropZeolite();
        Talc = new CropTalc();

        Chrome = new CropChrome();
        Magnesium = new CropMagnesium();

        OxygenBerry = new CropOxygenBerry();
        HydrogenBerry = new CropHydrogenBerry();
        ChlorineBerry = new CropChlorineBerry();
        NaturalGasBerry = new CropNaturalGasBerry();
        BenzeneBerry = new CropBenzeneBerry();
        NitrogenBerry = new CropNitrogenBerry();
        HeliumBerry = new CropHeliumBerry();
        ArgonBerry = new CropArgonBerry();
        RadonBerry = new CropRadonBerry();
        NeonBerry = new CropNeonBerry();
        KryptonBerry = new CropKryptonBerry();
        XenonBerry = new CropXenonBerry();
        OganessonBerry = new CropOganessonBerry();

        LightFuelBerry = new CropLightFuelBerry();
        HeavyFuelBerry = new CropHeavyFuelBerry();

        DieselBerry = new CropDieselBerry();
        NitricAcidBerry = new CropNitricAcidBerry();
        AceticAcidBerry = new CropAceticAcidBerry();
        HydricSulfideBerry = new CropHydricSulfideBerry();
        SulfuricAcidBerry = new CropSulfuricAcidBerry();
        EthenoneBerry = new CropEthenoneBerry();
        TetranitromethaneBerry = new CropTetranitromethaneBerry();
        HighCetaneDieselBerry = new CropHighCetaneDieselBerry();
        HighOctaneGasolineBerry = new CropHighOctaneGasolineBerry();
        CombustionPromoterBerry = new CropCombustionPromoterBerry();

        HoneyBerry = new CropHoneyBerry();
        Beeswax = new CropBeeswax();
        RoyalJelly = new CropRoyalJelly();
        Pollen = new CropPollen();
        Propolis = new CropPropolis();
        Silk = new CropSilk();
        Rubber = new CropRubber();
        CertusQuartz = new CropCertusQuartz();
        Firestone = new CropFirestone();
        Fluix = new CropFluix();
        DarkSteel = new CropDarkSteel();
        StainlessSteel = new CropStainlessSteel();
        ThaumicShards = new CropThaumicShards();
        SalisMundus = new CropSalisMundus();
        EnchantingDrops = new CropEnchantingDrops();

        FluorineBerry = new CropFluorineBerry();
        Pyrotheum = new CropPyrotheum();
        Cryotheum = new CropCryotheum();
        EnergeticAlloy = new CropEnergeticAlloy();
        VibrantAlloy = new CropVibrantAlloy();
        Neodymium = new CropNeodymium();
        Uranium = new CropUranium();
        Plutonium = new CropPlutonium();
        Thorium = new CropThorium();
        Indium = new CropIndium();
        Lapotron = new CropLapotron();
        if (Loader.isModLoaded("Botania")) {
            LargeBlackLotus = new CropLargeBlackLotus();
        }
        if (Loader.isModLoaded("AWWayofTime")) {
            BloodBerry = new CropBloodBerry();
            LpBerry = new CropLpBerry();
        }
        Sunnarium = new CropSunnarium();
        Enderium = new CropEnderium();
        Bedrockium = new CropBedrockium();
        Naquadah = new CropNaquadah();
        Quantium = new CropQuantium();

        RareEarth = new CropRareEarth();
        Europium = new CropEuropium();
        Trinium = new CropTrinium();
        Oriharukon = new CropOriharukon();
        DragonBloodBerry = new CropDragonBloodBerry();
        Lutetium = new CropLutetium();
        Americium = new CropAmericium();
        Naquadria = new CropNaquadria();
        Neutronium = new CropNeutronium();
        CosmicNeutronium = new CropCosmicNeutronium();
        Kevlar = new CropKevlar();
        InfinityCatalyst = new CropInfinityCatalyst();
        Infinity = new CropInfinity();

        AttunedWheat = new CropAttunedWheat();
        EldritchWheat = new CropEldritchWheat();
        EsotericWheat = new CropEsotericWheat();
        MysteriousWheat = new CropMysteriousWheat();
        ArcaneWheat = new CropArcaneWheat();
        CharmedWheat = new CropCharmedWheat();
        EnchantedWheat = new CropEnchantedWheat();
        SupernaturalWheat = new CropSupernaturalWheat();
        EtherealWheat = new CropEtherealWheat();
        InfernalWheat = new CropInfernalWheat();
        VisWheat = new CropVisWheat();
        RejuvenatingWheat = new CropRejuvenatingWheat();
        EmpoweringWheat = new CropEmpoweringWheat();

        LVBatteryBerry = new CropLVBatteryBerry();
        MVBatteryBerry = new CropMVBatteryBerry();
        HVBatteryBerry = new CropHVBatteryBerry();
        EVBatteryBerry = new CropEVBatteryBerry();
        IVBatteryBerry = new CropIVBatteryBerry();
        LuVBatteryBerry = new CropLuVBatteryBerry();
        ZPMBatteryBerry = new CropZPMBatteryBerry();
        UVBatteryBerry = new CropUVBatteryBerry();
        UHVBatteryBerry = new CropUHVBatteryBerry();
        UEVBatteryBerry = new CropUEVBatteryBerry();
        UIVBatteryBerry = new CropUIVBatteryBerry();
        UMVBatteryBerry = new CropUMVBatteryBerry();
        UXVBatteryBerry = new CropUXVBatteryBerry();
        MaxBatteryBerry = new CropMAXBatteryBerry();

        NaquadahFuelBerryMkI = new CropNaquadahFuelBerryMkI();
        NaquadahFuelBerryMkII = new CropNaquadahFuelBerryMkII();
        NaquadahFuelBerryMkIII = new CropNaquadahFuelBerryMkIII();
        NaquadahFuelBerryMkIV = new CropNaquadahFuelBerryMkIV();
        NaquadahFuelBerryMkV = new CropNaquadahFuelBerryMkV();
        NaquadahFuelBerryMkVI = new CropNaquadahFuelBerryMkVI();

        CircuitBoardULV = new CropCircuitBoard("circuitBoardULV", VoltageIndex.ULV);
        CircuitBoardLV = new CropCircuitBoard("circuitBoardLV", VoltageIndex.LV);
        CircuitBoardMV = new CropCircuitBoard("circuitBoardMV", VoltageIndex.MV);
        CircuitBoardHV = new CropCircuitBoard("circuitBoardHV", VoltageIndex.HV);
        CircuitBoardEV = new CropCircuitBoard("circuitBoardEV", VoltageIndex.EV);
        CircuitBoardIV = new CropCircuitBoard("circuitBoardIV", VoltageIndex.IV);
        CircuitBoardLuV = new CropCircuitBoard("circuitBoardLuV", VoltageIndex.LuV);
        CircuitBoardZPM = new CropCircuitBoard("circuitBoardZPM", VoltageIndex.ZPM);
        CircuitBoardUV = new CropCircuitBoard("circuitBoardUV", VoltageIndex.UV);
        CircuitBoardUHV = new CropCircuitBoard("circuitBoardUHV", VoltageIndex.UHV);
        CircuitBoardUEV = new CropCircuitBoard("circuitBoardUEV", VoltageIndex.UEV);
        CircuitBoardUIV = new CropCircuitBoard("circuitBoardUIV", VoltageIndex.UIV);
        CircuitBoardUMV = new CropCircuitBoard("circuitBoardUMV", VoltageIndex.UMV);
        CircuitBoardUXV = new CropCircuitBoard("circuitBoardUXV", VoltageIndex.UXV);
        CircuitBoardMAX = new CropCircuitBoard("circuitBoardMAX", VoltageIndex.MAX);

        // These keep their crop page in NEI but lose every recipe and both ways of obtaining a seed.
        NO_RECIPE_CROPS.clear();
        NO_RECIPE_CROPS.addAll(
            Arrays.asList(
                Amethyst,
                Topaz,
                Opal,
                Jade,
                Amber,
                BlueTopaz,
                Borax,
                Cryolite,
                Spodumene,
                Lepidolite,
                Zeolite,
                Talc,
                CircuitBoardULV,
                CircuitBoardLV,
                CircuitBoardMV,
                CircuitBoardHV,
                CircuitBoardEV,
                CircuitBoardIV,
                CircuitBoardLuV,
                CircuitBoardZPM,
                CircuitBoardUV,
                CircuitBoardUHV,
                CircuitBoardUEV,
                CircuitBoardUIV,
                CircuitBoardUMV,
                CircuitBoardUXV,
                CircuitBoardMAX));
    }

    /**
     * True when {@code crop} should get recipes.
     *
     * <p>
     * Crops that are not ours (base mod crops, or anything else) always answer true: this set only ever names crops
     * from this addon.
     */
    public static boolean hasRecipes(ICropCard crop) {
        return !NO_RECIPE_CROPS.contains(crop);
    }

    /**
     * Every crop, in registration order.
     *
     * <p>
     * Registration, the mutation loader and the fake recipe loader all need the full list, and keeping three
     * hand-maintained copies of it means every new crop is a chance to add it to two of them and forget the third. The
     * symptom of forgetting here is silent: the crop still exists, it just never shows up in the crop machines.
     */
    public static List<ExtraCropCard> all() {
        List<ExtraCropCard> crops = new ArrayList<>();
        crops.add(Amethyst);
        crops.add(Topaz);
        crops.add(Opal);
        crops.add(Jade);
        crops.add(Amber);
        crops.add(BlueTopaz);
        crops.add(Grossular);

        crops.add(Borax);
        crops.add(Cryolite);
        crops.add(Spodumene);
        crops.add(Lepidolite);
        crops.add(Zeolite);
        crops.add(Talc);

        crops.add(Chrome);
        crops.add(Magnesium);

        crops.add(OxygenBerry);
        crops.add(HydrogenBerry);
        crops.add(ChlorineBerry);
        crops.add(NaturalGasBerry);
        crops.add(BenzeneBerry);
        crops.add(NitrogenBerry);
        crops.add(HeliumBerry);
        crops.add(ArgonBerry);
        crops.add(RadonBerry);
        crops.add(NeonBerry);
        crops.add(KryptonBerry);
        crops.add(XenonBerry);
        crops.add(OganessonBerry);

        crops.add(LightFuelBerry);
        crops.add(HeavyFuelBerry);

        crops.add(DieselBerry);
        crops.add(NitricAcidBerry);
        crops.add(AceticAcidBerry);
        crops.add(HydricSulfideBerry);
        crops.add(SulfuricAcidBerry);
        crops.add(EthenoneBerry);
        crops.add(TetranitromethaneBerry);
        crops.add(HighCetaneDieselBerry);
        crops.add(CombustionPromoterBerry);

        crops.add(HoneyBerry);
        crops.add(Beeswax);
        crops.add(RoyalJelly);
        crops.add(Pollen);
        crops.add(Propolis);
        crops.add(Silk);
        crops.add(Rubber);
        crops.add(CertusQuartz);
        crops.add(Firestone);
        crops.add(Fluix);
        crops.add(DarkSteel);
        crops.add(StainlessSteel);
        crops.add(ThaumicShards);
        crops.add(SalisMundus);
        crops.add(EnchantingDrops);

        crops.add(FluorineBerry);
        crops.add(Pyrotheum);
        crops.add(Cryotheum);
        crops.add(EnergeticAlloy);
        crops.add(VibrantAlloy);
        crops.add(Neodymium);
        crops.add(Uranium);
        crops.add(Plutonium);
        crops.add(Thorium);
        crops.add(Indium);
        crops.add(Lapotron);
        crops.add(Sunnarium);
        crops.add(Enderium);
        crops.add(Bedrockium);
        crops.add(Naquadah);
        crops.add(Quantium);

        crops.add(RareEarth);
        crops.add(Europium);
        crops.add(Trinium);
        crops.add(Oriharukon);
        crops.add(DragonBloodBerry);
        crops.add(Lutetium);
        crops.add(Americium);
        crops.add(Naquadria);
        crops.add(Neutronium);
        crops.add(CosmicNeutronium);
        crops.add(Kevlar);
        crops.add(InfinityCatalyst);
        crops.add(Infinity);

        crops.add(AttunedWheat);
        crops.add(EldritchWheat);
        crops.add(EsotericWheat);
        crops.add(MysteriousWheat);
        crops.add(ArcaneWheat);
        crops.add(CharmedWheat);
        crops.add(EnchantedWheat);
        crops.add(SupernaturalWheat);
        crops.add(EtherealWheat);
        crops.add(InfernalWheat);
        crops.add(VisWheat);
        crops.add(RejuvenatingWheat);
        crops.add(EmpoweringWheat);

        crops.add(LVBatteryBerry);
        crops.add(MVBatteryBerry);
        crops.add(HVBatteryBerry);
        crops.add(EVBatteryBerry);
        crops.add(IVBatteryBerry);
        crops.add(LuVBatteryBerry);
        crops.add(ZPMBatteryBerry);
        crops.add(UVBatteryBerry);
        crops.add(UHVBatteryBerry);
        crops.add(UEVBatteryBerry);
        crops.add(UIVBatteryBerry);
        crops.add(UMVBatteryBerry);
        crops.add(UXVBatteryBerry);
        crops.add(MaxBatteryBerry);
        crops.add(NaquadahFuelBerryMkI);
        crops.add(NaquadahFuelBerryMkII);
        crops.add(NaquadahFuelBerryMkIII);
        crops.add(NaquadahFuelBerryMkIV);
        crops.add(NaquadahFuelBerryMkV);
        crops.add(NaquadahFuelBerryMkVI);
        crops.add(HighOctaneGasolineBerry);
        if (LargeBlackLotus != null) {
            crops.add(LargeBlackLotus);
        }
        if (BloodBerry != null) {
            crops.add(BloodBerry);
        }
        if (LpBerry != null) {
            crops.add(LpBerry);
        }
        crops.addAll(ExtraAspectCropLoader.all());
        crops.add(CircuitBoardULV);
        crops.add(CircuitBoardLV);
        crops.add(CircuitBoardMV);
        crops.add(CircuitBoardHV);
        crops.add(CircuitBoardEV);
        crops.add(CircuitBoardIV);
        crops.add(CircuitBoardLuV);
        crops.add(CircuitBoardZPM);
        crops.add(CircuitBoardUV);
        crops.add(CircuitBoardUHV);
        crops.add(CircuitBoardUEV);
        crops.add(CircuitBoardUIV);
        crops.add(CircuitBoardUMV);
        crops.add(CircuitBoardUXV);
        crops.add(CircuitBoardMAX);
        return crops;
    }
}
