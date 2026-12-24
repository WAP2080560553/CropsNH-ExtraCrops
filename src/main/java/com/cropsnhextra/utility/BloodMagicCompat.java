package com.cropsnhextra.utility;

import java.lang.reflect.Method;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import com.gtnewhorizon.cropsnh.utility.LogHelper;

import cpw.mods.fml.common.Loader;

/**
 * Reflection bridge to Blood Magic's altar and soul network API.
 *
 * <p>
 * Blood Magic is not a compile-time dependency of this addon, so the handful of operations used by the blood berry and
 * LP berry (finding a Blood Altar near a player, filling its tank and adding LP to the player's network) are performed
 * through reflection on {@code IBloodAltar}, {@code TEAltar} and {@code SoulNetworkHandler}. Every entry point degrades
 * to a no-op when Blood Magic is absent.
 */
public final class BloodMagicCompat {

    private static final String BLOOD_MAGIC_MOD_ID = "AWWayofTime";

    private static boolean checked = false;
    private static boolean available = false;

    private static Class<?> bloodAltarClass;
    private static Method fillMainTankMethod;
    private static Method getUsernameMethod;
    private static Method addCurrentEssenceToMaximumMethod;

    private BloodMagicCompat() {}

    /** True when Blood Magic is loaded and all reflected members resolved. */
    public static boolean isAvailable() {
        return init();
    }

    /** Resolves the reflected API once; safe to call from preInit. */
    public static boolean init() {
        if (checked) return available;
        checked = true;
        if (!Loader.isModLoaded(BLOOD_MAGIC_MOD_ID)) return false;
        try {
            bloodAltarClass = Class.forName("WayofTime.alchemicalWizardry.api.tile.IBloodAltar");
            Class<?> altarClass = Class.forName("WayofTime.alchemicalWizardry.common.tileEntity.TEAltar");
            fillMainTankMethod = altarClass.getMethod("fillMainTank", int.class);
            Class<?> networkClass = Class.forName("WayofTime.alchemicalWizardry.api.soulNetwork.SoulNetworkHandler");
            getUsernameMethod = networkClass.getMethod("getUsername", EntityPlayer.class);
            addCurrentEssenceToMaximumMethod = networkClass.getMethod(
                "addCurrentEssenceToMaximum",
                String.class,
                int.class,
                int.class);
            available = true;
        } catch (Throwable t) {
            LogHelper.error("Failed to resolve the Blood Magic API: " + t);
            available = false;
        }
        return available;
    }

    /**
     * Finds the first Blood Altar in the 5x5x4 box Blood Magic itself searches around a position.
     *
     * @return the altar tile entity, or null when none is in range
     */
    public static Object findAltar(World world, double x, double y, double z) {
        if (!init()) return null;
        int bx = (int) Math.floor(x);
        int by = (int) Math.floor(y);
        int bz = (int) Math.floor(z);
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 1; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    TileEntity te = world.getTileEntity(bx + dx, by + dy, bz + dz);
                    if (te != null && bloodAltarClass.isInstance(te)) return te;
                }
            }
        }
        return null;
    }

    /** Adds up to {@code amount} LP to the altar's main tank, clamped to its capacity; returns LP actually added. */
    public static int fillAltar(Object altar, int amount) {
        if (!init() || altar == null) return 0;
        try {
            Object result = fillMainTankMethod.invoke(altar, amount);
            return result instanceof Integer ? (Integer) result : 0;
        } catch (Throwable t) {
            LogHelper.error("Failed to fill a Blood Altar: " + t);
            return 0;
        }
    }

    /**
     * Adds {@code amount} LP to the player's soul network. The maximum is passed as {@link Integer#MAX_VALUE} so the
     * full amount is added regardless of the player's orb tier; Blood Magic's own {@code AddToNetworkEvent} still
     * applies and can cancel the addition.
     *
     * @return LP actually added
     */
    public static int addLp(EntityPlayer player, int amount) {
        if (!init() || player == null) return 0;
        try {
            Object username = getUsernameMethod.invoke(null, player);
            if (!(username instanceof String)) return 0;
            Object result = addCurrentEssenceToMaximumMethod.invoke(null, username, amount, Integer.MAX_VALUE);
            return result instanceof Integer ? (Integer) result : 0;
        } catch (Throwable t) {
            LogHelper.error("Failed to add LP to the soul network: " + t);
            return 0;
        }
    }
}
