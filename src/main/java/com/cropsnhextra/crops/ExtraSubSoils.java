package com.cropsnhextra.crops;

import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;

import gregtech.api.enums.Materials;

/**
 * Sub-soil requirements added by this addon.
 *
 * <p>
 * A sub-soil requirement is the block CropsNH looks at <em>below</em> the crop stick's soil: the crop stick sits on
 * dirt, and the block underneath the dirt decides whether the crop may grow. CropsNH ships 62 of these and only two of
 * them ({@code chrome} and {@code magnesium}) are not yet used by any of its own crops; every other one this addon
 * needs has to be created here.
 *
 * <p>
 * {@link SubSoilRequirement#get(String)} is a lazy singleton factory keyed by name, so creating one with a fresh name is
 * safe and cannot collide with the base mod. The name is also the lang key suffix: the tooltip is looked up as
 * {@code cropsnh_growthReq.subSoil.<name>}, which is a global translation key, so this addon's lang file can supply it
 * even though the prefix belongs to the base mod's namespace.
 */
public final class ExtraSubSoils {

    private ExtraSubSoils() {}

    // gems
    public static final SubSoilRequirement amethyst = SubSoilRequirement.get("amethyst");
    public static final SubSoilRequirement topaz = SubSoilRequirement.get("topaz");
    public static final SubSoilRequirement opal = SubSoilRequirement.get("opal");
    public static final SubSoilRequirement jade = SubSoilRequirement.get("jade");
    public static final SubSoilRequirement amber = SubSoilRequirement.get("amber");
    public static final SubSoilRequirement blueTopaz = SubSoilRequirement.get("blueTopaz");

    // industrial minerals
    public static final SubSoilRequirement borax = SubSoilRequirement.get("borax");
    public static final SubSoilRequirement cryolite = SubSoilRequirement.get("cryolite");
    public static final SubSoilRequirement spodumene = SubSoilRequirement.get("spodumene");
    public static final SubSoilRequirement lepidolite = SubSoilRequirement.get("lepidolite");
    public static final SubSoilRequirement zeolite = SubSoilRequirement.get("zeolite");
    public static final SubSoilRequirement talc = SubSoilRequirement.get("talc");

    // bee themed materials
    public static final SubSoilRequirement certusQuartz = SubSoilRequirement.get("certusQuartz");
    public static final SubSoilRequirement firestone = SubSoilRequirement.get("firestone");
    public static final SubSoilRequirement fluix = SubSoilRequirement.get("fluix");
    public static final SubSoilRequirement darkSteel = SubSoilRequirement.get("darkSteel");
    public static final SubSoilRequirement stainlessSteel = SubSoilRequirement.get("stainlessSteel");

    // 0.0.14 HV~IV materials
    public static final SubSoilRequirement neodymium = SubSoilRequirement.get("neodymium");
    public static final SubSoilRequirement uranium = SubSoilRequirement.get("uranium");
    public static final SubSoilRequirement plutonium = SubSoilRequirement.get("plutonium");
    public static final SubSoilRequirement thorium = SubSoilRequirement.get("thorium");
    public static final SubSoilRequirement indium = SubSoilRequirement.get("indium");
    public static final SubSoilRequirement sunnarium = SubSoilRequirement.get("sunnarium");
    public static final SubSoilRequirement enderium = SubSoilRequirement.get("enderium");
    public static final SubSoilRequirement bedrockium = SubSoilRequirement.get("bedrockium");
    public static final SubSoilRequirement naquadah = SubSoilRequirement.get("naquadah");
    public static final SubSoilRequirement quantium = SubSoilRequirement.get("quantium");

    // 0.0.15 LuV~UEV materials
    public static final SubSoilRequirement europium = SubSoilRequirement.get("europium");
    public static final SubSoilRequirement trinium = SubSoilRequirement.get("trinium");
    public static final SubSoilRequirement oriharukon = SubSoilRequirement.get("oriharukon");
    public static final SubSoilRequirement lutetium = SubSoilRequirement.get("lutetium");
    public static final SubSoilRequirement americium = SubSoilRequirement.get("americium");
    public static final SubSoilRequirement naquadria = SubSoilRequirement.get("naquadria");
    public static final SubSoilRequirement neutronium = SubSoilRequirement.get("neutronium");
    public static final SubSoilRequirement cosmicNeutronium = SubSoilRequirement.get("cosmicNeutronium");
    public static final SubSoilRequirement infinityCatalyst = SubSoilRequirement.get("infinityCatalyst");

    /**
     * Populates every requirement above.
     *
     * <p>
     * Runs after CropsNH's own {@code SubSoilRequirementLoader}, so the two {@code chrome} and {@code magnesium} entries
     * inherited from the base mod are already filled in and are deliberately not touched again here: re-registering
     * their ore dictionaries would be harmless but redundant.
     *
     * <p>
     * Each entry gets both the ore dictionary names and the GregTech material, because the two cover different blocks.
     * GregTech ores are {@code GTBlockOre} tile entities that are matched through the material, while the compressed
     * gem and metal blocks are plain blocks that are only reachable through {@code block<Name>}.
     */
    public static void init() {
        // spotless:off
        amethyst.addBlockAndOreDict("Amethyst").addMaterial(Materials.Amethyst);
        topaz.addBlockAndOreDict("Topaz").addMaterial(Materials.Topaz);
        opal.addBlockAndOreDict("Opal").addMaterial(Materials.Opal);
        jade.addBlockAndOreDict("Jade").addMaterial(Materials.Jade);
        amber.addBlockAndOreDict("Amber").addMaterial(Materials.Amber);
        blueTopaz.addBlockAndOreDict("BlueTopaz").addMaterial(Materials.BlueTopaz);

        borax.addBlockAndOreDict("Borax").addMaterial(Materials.Borax);
        cryolite.addBlockAndOreDict("Cryolite").addMaterial(Materials.Cryolite);
        spodumene.addBlockAndOreDict("Spodumene").addMaterial(Materials.Spodumene);
        lepidolite.addBlockAndOreDict("Lepidolite").addMaterial(Materials.Lepidolite);
        zeolite.addBlockAndOreDict("Zeolite").addMaterial(Materials.Zeolite);
        talc.addBlockAndOreDict("Talc").addMaterial(Materials.Talc);

        certusQuartz.addBlockAndOreDict("CertusQuartz").addMaterial(Materials.CertusQuartz);
        firestone.addBlockAndOreDict("Firestone").addMaterial(Materials.Firestone);
        fluix.addBlockAndOreDict("Fluix").addMaterial(Materials.Fluix);
        darkSteel.addBlockAndOreDict("DarkSteel").addMaterial(Materials.DarkSteel);
        stainlessSteel.addBlockAndOreDict("StainlessSteel").addMaterial(Materials.StainlessSteel);

        neodymium.addBlockAndOreDict("Neodymium").addMaterial(Materials.Neodymium);
        uranium.addBlockAndOreDict("Uranium").addMaterial(Materials.Uranium);
        plutonium.addBlockAndOreDict("Plutonium").addMaterial(Materials.Plutonium);
        thorium.addBlockAndOreDict("Thorium").addMaterial(Materials.Thorium);
        indium.addBlockAndOreDict("Indium").addMaterial(Materials.Indium);
        sunnarium.addBlockAndOreDict("Sunnarium").addMaterial(Materials.Sunnarium);
        enderium.addBlockAndOreDict("Enderium").addMaterial(Materials.Enderium);
        bedrockium.addBlockAndOreDict("Bedrockium").addMaterial(Materials.Bedrockium);
        naquadah.addBlockAndOreDict("Naquadah").addMaterial(Materials.Naquadah);
        quantium.addBlockAndOreDict("Quantium").addMaterial(Materials.Quantium);

        europium.addBlockAndOreDict("Europium").addMaterial(Materials.Europium);
        trinium.addBlockAndOreDict("Trinium").addMaterial(Materials.Trinium);
        oriharukon.addBlockAndOreDict("Oriharukon").addMaterial(Materials.Oriharukon);
        lutetium.addBlockAndOreDict("Lutetium").addMaterial(Materials.Lutetium);
        americium.addBlockAndOreDict("Americium").addMaterial(Materials.Americium);
        naquadria.addBlockAndOreDict("Naquadria").addMaterial(Materials.Naquadria);
        neutronium.addBlockAndOreDict("Neutronium").addMaterial(Materials.Neutronium);
        cosmicNeutronium.addBlockAndOreDict("CosmicNeutronium").addMaterial(Materials.CosmicNeutronium);
        infinityCatalyst.addBlockAndOreDict("InfinityCatalyst").addMaterial(Materials.InfinityCatalyst);
        // spotless:on
    }
}
