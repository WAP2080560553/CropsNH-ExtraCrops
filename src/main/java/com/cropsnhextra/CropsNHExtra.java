package com.cropsnhextra;

import net.minecraftforge.common.MinecraftForge;

import com.cropsnhextra.crops.ExtraCircuitAssemblers;
import com.cropsnhextra.crops.ExtraCropLoader;
import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.handler.CircuitBoardPlantingHandler;
import com.cropsnhextra.items.ExtraItems;
import com.cropsnhextra.loaders.ExtraFakeRecipeLoader;
import com.cropsnhextra.loaders.ExtraGTRecipeLoader;
import com.cropsnhextra.loaders.ExtraGeneratorLoader;
import com.cropsnhextra.loaders.ExtraMutationLoader;
import com.cropsnhextra.proxy.CommonProxy;
import com.cropsnhextra.reference.ExtraReference;
import com.cropsnhextra.utility.BloodMagicCompat;
import com.cropsnhextra.utility.ExtraBatteryBerryFluids;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLInterModComms;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

/**
 * Entry point for CropsNH Extra Crops.
 *
 * <p>
 * This addon adds crops, the battery berry juices (14 fluids) and the battery berry solid electricity items (14 plain
 * items). It registers no blocks and no tile entities of its own: every crop grows on CropsNH's crop sticks and every
 * seed is an instance of CropsNH's generic seed item, so all the rendering, harvesting and machine logic stays in the
 * base mod and this addon only has to supply crop definitions, fluids, items and recipes.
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
     * Registers the client renderer hook, the battery berry juices and the battery berry solid electricity items.
     *
     * <p>
     * Sub-soil requirements are created in {@code postInit} rather than here on purpose: their ore dictionary entries
     * only exist once every mod has registered its items, and {@code SubSoilRequirement.addBlockAndOreDict} resolves
     * those entries immediately.
     */
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ExtraBatteryBerryFluids.preInit();
        ExtraItems.preInit();
        BloodMagicCompat.init();
        ExtraGeneratorLoader.preInit();
        MinecraftForge.EVENT_BUS.register(new CircuitBoardPlantingHandler());
        if (Loader.isModLoaded("Waila")) {
            FMLInterModComms.sendMessage(
                "Waila",
                "register",
                "com.cropsnhextra.compatibility.CircuitBoardWailaProvider.register");
        }
        proxy.registerRenderers();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Intentionally empty: everything this addon registers is registered in preInit or postInit.
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        ExtraSoils.init();
        ExtraCircuitAssemblers.init();
        ExtraSubSoils.init();
        ExtraCropLoader.postInit();
        ExtraMutationLoader.postInit();
        ExtraFakeRecipeLoader.postInit();
        ExtraGTRecipeLoader.postInit();
        ExtraGeneratorLoader.postInit();
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        // CropsNH prunes mutation pools with fewer than two members on server start, so a pool that only this addon
        // populates would be discarded before any player could use it. Every pool joined above is shared with the base
        // mod and already has members, so no hook is needed; this handler is kept as the place to do it if a pool of
        // our own is ever added.
    }
}
