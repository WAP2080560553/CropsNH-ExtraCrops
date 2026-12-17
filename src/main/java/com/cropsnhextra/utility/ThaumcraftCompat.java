package com.cropsnhextra.utility;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

/**
 * Reflection bridge to Thaumcraft's aura node API.
 *
 * <p>
 * Thaumcraft is not a compile-time dependency of this addon: it is not published on the GTNH Maven and the addon
 * has to keep working in packs where it is missing. The handful of node operations used by the 0.0.16 wheat crops
 * (detecting a node near a crop, recharging it and growing it) are therefore performed through reflection on
 * {@code thaumcraft.api.nodes.INode}, {@code thaumcraft.api.aspects.AspectList} and
 * {@code thaumcraft.api.aspects.Aspect}. Every entry point degrades to a no-op when Thaumcraft is absent.
 *
 * <p>
 * The node growth and recharge logic mirrors MagicBees' {@code NodeHelper} so the crops behave like the Empowering
 * and Rejuvenating bees they are modelled after: the Empowering crop adds random aspects to nodes within range
 * (respecting the node aspect cap of 256), and the Rejuvenating crop restores the aspects of nearby nodes back up to
 * their base values.
 */
public final class ThaumcraftCompat {

    /** Aspect cap used by MagicBees for nodes grown by Empowering bees. */
    private static final int MAX_ASPECT_AMOUNT = 256;

    /** Aspect tags of the six primal aspects, used for the weighted random aspect pick. */
    private static final String[] PRIMAL_TAGS = { "earth", "water", "fire", "air", "order", "entropy" };

    private static boolean checked = false;
    private static boolean available = false;

    private static Class<?> nodeClass;
    private static Class<?> aspectClass;
    private static Class<?> aspectListClass;
    private static Method nodeGetAspectsBase;
    private static Method nodeGetAspects;
    private static Method nodeAddToContainer;
    private static Method listGetAmount;
    private static Method listAdd;
    private static Method listVisSize;
    private static Method listGetAspects;
    private static Field aspectMapField;

    private ThaumcraftCompat() {}

    /** True when Thaumcraft's node API is present and all reflected members resolved. */
    public static boolean isAvailable() {
        return init();
    }

    private static boolean init() {
        if (checked) return available;
        checked = true;
        try {
            nodeClass = Class.forName("thaumcraft.api.nodes.INode");
            aspectClass = Class.forName("thaumcraft.api.aspects.Aspect");
            aspectListClass = Class.forName("thaumcraft.api.aspects.AspectList");
            nodeGetAspectsBase = nodeClass.getMethod("getAspectsBase");
            nodeGetAspects = nodeClass.getMethod("getAspects");
            nodeAddToContainer = nodeClass.getMethod("addToContainer", aspectClass, int.class);
            listGetAmount = aspectListClass.getMethod("getAmount", aspectClass);
            listAdd = aspectListClass.getMethod("add", aspectClass, int.class);
            listVisSize = aspectListClass.getMethod("visSize");
            listGetAspects = aspectListClass.getMethod("getAspects");
            aspectMapField = aspectClass.getField("aspects");
            available = true;
        } catch (Throwable t) {
            available = false;
        }
        return available;
    }

    // region node lookup

    /** True when at least one aura node lies within {@code range} blocks of the given position. */
    public static boolean hasNodeNearby(World world, int x, int y, int z, double range) {
        return !nodesInRange(world, x, y, z, range).isEmpty();
    }

    private static List<TileEntity> nodesInRange(World world, int x, int y, int z, double range) {
        if (!init() || world == null) return Collections.emptyList();
        List<TileEntity> nodes = new ArrayList<>();
        double rangeSq = range * range;
        int chunkRadius = (int) Math.ceil(range / 16.0) + 1;
        int cx = x >> 4;
        int cz = z >> 4;
        for (int dx = -chunkRadius; dx <= chunkRadius; dx++) {
            for (int dz = -chunkRadius; dz <= chunkRadius; dz++) {
                if (!world.getChunkProvider()
                    .chunkExists(cx + dx, cz + dz)) continue;
                Chunk chunk = world.getChunkFromChunkCoords(cx + dx, cz + dz);
                if (chunk == null || chunk.chunkTileEntityMap == null) continue;
                for (Object o : chunk.chunkTileEntityMap.values()) {
                    if (!(o instanceof TileEntity)) continue;
                    TileEntity te = (TileEntity) o;
                    if (!nodeClass.isInstance(te)) continue;
                    double ddx = te.xCoord - x;
                    double ddy = te.yCoord - y;
                    double ddz = te.zCoord - z;
                    if (ddx * ddx + ddy * ddy + ddz * ddz <= rangeSq) nodes.add(te);
                }
            }
        }
        return nodes;
    }

    // endregion node lookup

    // region node effects

    /**
     * Adds random aspects to nodes within range, the way the Empowering bee does.
     *
     * @return true when at least one node grew
     */
    public static boolean growNodeInRange(World world, int x, int y, int z, double range) {
        if (!init() || world == null) return false;
        List<TileEntity> nodes = nodesInRange(world, x, y, z, range);
        if (nodes.isEmpty()) return false;
        Collections.shuffle(nodes, world.rand);
        Random rand = world.rand;
        for (TileEntity te : nodes) {
            Object aspectsBase = invoke(nodeGetAspectsBase, te);
            if (aspectsBase == null) continue;
            int visSize = Math.max(1, (Integer) invoke(listVisSize, aspectsBase));
            if (rand.nextInt(visSize) >= 120) continue;
            for (int attempt = 0; attempt < 20; attempt++) {
                Object aspect = weightedRandomAspect(rand);
                if (aspect == null) break;
                int current = (Integer) invoke(listGetAmount, aspectsBase, aspect);
                if (current > MAX_ASPECT_AMOUNT - 1) continue;
                int amount = 1 + rand.nextInt(2);
                invoke(listAdd, aspectsBase, aspect, amount);
                Object aspects = invoke(nodeGetAspects, te);
                if (aspects != null) invoke(listAdd, aspects, aspect, amount);
                updateNode(te, world);
                return true;
            }
        }
        return false;
    }

    /**
     * Restores aspects of nodes within range back up to their base values, the way the Rejuvenating bee does.
     *
     * @return true when at least one node was recharged
     */
    public static boolean rechargeNodeInRange(World world, int x, int y, int z, double range) {
        if (!init() || world == null) return false;
        List<TileEntity> nodes = nodesInRange(world, x, y, z, range);
        if (nodes.isEmpty()) return false;
        Collections.shuffle(nodes, world.rand);
        Random rand = world.rand;
        boolean changed = false;
        for (TileEntity te : nodes) {
            Object aspectsBase = invoke(nodeGetAspectsBase, te);
            Object aspects = invoke(nodeGetAspects, te);
            if (aspectsBase == null || aspects == null) continue;
            Object[] aspectArray = (Object[]) invoke(listGetAspects, aspects);
            if (aspectArray == null) continue;
            for (Object aspect : aspectArray) {
                if (aspect == null) continue;
                int baseAmount = (Integer) invoke(listGetAmount, aspectsBase, aspect);
                int currentAmount = (Integer) invoke(listGetAmount, aspects, aspect);
                int diff = baseAmount - currentAmount;
                if (diff >= 1) {
                    invoke(nodeAddToContainer, te, aspect, 1 + rand.nextInt(diff));
                    changed = true;
                }
            }
            if (changed) updateNode(te, world);
        }
        return changed;
    }

    private static Object weightedRandomAspect(Random rand) {
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> map = (Map<String, Object>) aspectMapField.get(null);
            if (map == null || map.isEmpty()) return null;
            if (rand.nextFloat() <= 0.685f) {
                List<Object> all = new ArrayList<>(map.values());
                return all.get(rand.nextInt(all.size()));
            }
            Object aspect = map.get(PRIMAL_TAGS[rand.nextInt(PRIMAL_TAGS.length)]);
            if (aspect != null) return aspect;
            List<Object> all = new ArrayList<>(map.values());
            return all.get(rand.nextInt(all.size()));
        } catch (Throwable t) {
            return null;
        }
    }

    private static void updateNode(TileEntity te, World world) {
        te.markDirty();
        world.markBlockForUpdate(te.xCoord, te.yCoord, te.zCoord);
    }

    private static Object invoke(Method method, Object target, Object... args) {
        try {
            return method.invoke(target, args);
        } catch (Throwable t) {
            return null;
        }
    }

    // endregion node effects
}
