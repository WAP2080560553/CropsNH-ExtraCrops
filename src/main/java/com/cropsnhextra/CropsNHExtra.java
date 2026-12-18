package com.cropsnhextra;

import com.cropsnhextra.crops.ExtraCropLoader;
import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.loaders.ExtraFakeRecipeLoader;
import com.cropsnhextra.loaders.ExtraGTRecipeLoader;
import com.cropsnhextra.loaders.ExtraMutationLoader;
import com.cropsnhextra.proxy.CommonProxy;
import com.cropsnhextra.reference.ExtraReference;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

/**
 * Entry point for CropsNH Extra Crops.
 *
 * <p>
 * This addon adds crops only. It registers no blocks, no items and no tile entities of its own: every crop grows on
 * CropsNH's crop sticks and every seed is an instance of CropsNH's generic seed item, so all the rendering, harvesting
 * and machine logic stays in the base mod and this addon only has to supply crop definitions and recipes.
 *
 * <p>
 * The load order is the whole design of this class, and it is why {@code required-after:cropsnh} is not optional:
 *
 * <ol>
 * <li>CropsNH's {@code postInit} runs first and fills in its soil lists, its sub-soil requirements, its own crops, its
 * mutations and the fake NEI recipes for its machines.</li>
 * <li>This addon's {@code postInit} then adds its extra soils (battery buffers), creates its sub-soil requirements,
 * instantiates and registers its crops, adds its mutations, rebuilds the fake recipes so the new crops appear in the
 * four crop machines, and finally registers the GregTech processing recipes for the crops that have one.</li>
 * </ol>
 *
 * <p>
 * The mutation step has to sit between crop registration and recipe generation: a mutation can only reference crops
 * that are already registered, and the breeder recipe loader reads the mutation registry. The GregTech recipes come last
 * because they consume the berry items, which only exist once the material leaf variants have been registered.
 */
@Mod(
    modid = ExtraReference.MOD_ID,
    name = ExtraReference.MOD_NAME,
    version = ExtraReference.VERSION,
    dependencies = "required-after:" + ExtraReference.CROPSNH_MOD_ID
        + "; required-after:gregtech; required-after:gtnhlib",
    acceptedMinecraftVersions = "[1.7.10]")
public class CropsNHExtra {

    @Mod.Instance(ExtraReference.MOD_ID)
    public static CropsNHExtra instance;

    @SidedProxy(
        clientSide = ExtraReference.CLIENT_PROXY_CLASS,
        serverSide = ExtraReference.SERVER_PROXY_CLASS)
    public static CommonProxy proxy;

    /**
     * Nothing to do here beyond the client renderer hook.
     *
     * <p>
     * Sub-soil requirements are created in {@code postInit} rather than here on purpose: their ore dictionary entries
     * only exist once every mod has registered its items, and {@code SubSoilRequirement.addBlockAndOreDict} resolves
     * those entries immediately.
     */
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.registerRenderers();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Intentionally empty: this addon has no blocks, items, fluids or tile entities to register.
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        ExtraSoils.init();
        ExtraSubSoils.init();
        ExtraCropLoader.postInit();
        ExtraMutationLoader.postInit();
        ExtraFakeRecipeLoader.postInit();
        ExtraGTRecipeLoader.postInit();
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        // CropsNH prunes mutation pools with fewer than two members on server start, so a pool that only this addon
        // populates would be discarded before any player could use it. Every pool joined above is shared with the base
        // mod and already has members, so no hook is needed; this handler is kept as the place to do it if a pool of
        // our own is ever added.
    }
}
