package com.cropsnhextra.utility;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

import cpw.mods.fml.common.registry.GameRegistry;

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
    private static final String[] PRIMAL_TAGS = { "terra", "aqua", "ignis", "aer", "ordo", "perditio" };

    /** Aspect tags of the six primal aspects in the order used for the mana bean drop. */
    public static final String[] PRIMAL_ASPECTS = { "air", "fire", "water", "earth", "order", "entropy" };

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

    private static boolean manaChecked = false;
    private static boolean manaAvailable = false;
    private static Method manaBeanSetAspects;
    private static Constructor<?> aspectListCtor;
    private static Field[] primalAspectFields;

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

    // region mana beans

    /**
     * Builds a Thaumcraft mana bean carrying one point of the given primal aspect, or null when Thaumcraft is absent.
     *
     * <p>
     * Mirrors the base mod's mana bean crop: the bean is an {@code ItemManaBean} whose aspects are set through
     * {@code setAspects(ItemStack, AspectList)}. Everything is done reflectively so Thaumcraft stays optional at
     * compile time.
     */
    public static ItemStack createManaBean(String aspectTag, int amount) {
        if (!initManaBean()) return null;
        int index = primalAspectIndex(aspectTag);
        if (index < 0) return null;
        try {
            Item item = GameRegistry.findItem("Thaumcraft", "ItemManaBean");
            if (item == null) return null;
            Object aspect = primalAspectFields[index].get(null);
            if (aspect == null) return null;
            Object list = aspectListCtor.newInstance();
            listAdd.invoke(list, aspect, 1);
            ItemStack stack = new ItemStack(item, amount, 0);
            manaBeanSetAspects.invoke(item, stack, list);
            return stack;
        } catch (Throwable t) {
            return null;
        }
    }

    private static int primalAspectIndex(String tag) {
        if (tag == null) return -1;
        for (int i = 0; i < PRIMAL_ASPECTS.length; i++) {
            if (PRIMAL_ASPECTS[i].equalsIgnoreCase(tag)) return i;
        }
        return -1;
    }

    private static boolean initManaBean() {
        if (manaChecked) return manaAvailable;
        manaChecked = true;
        try {
            Class<?> beanClass = Class.forName("thaumcraft.common.items.ItemManaBean");
            Class<?> aspectClass = Class.forName("thaumcraft.api.aspects.Aspect");
            Class<?> aspectListClass = Class.forName("thaumcraft.api.aspects.AspectList");
            manaBeanSetAspects = beanClass.getMethod("setAspects", ItemStack.class, aspectListClass);
            aspectListCtor = aspectListClass.getConstructor();
            listAdd = aspectListClass.getMethod("add", aspectClass, int.class);
            primalAspectFields = new Field[PRIMAL_ASPECTS.length];
            for (int i = 0; i < PRIMAL_ASPECTS.length; i++) {
                primalAspectFields[i] = aspectClass.getField(PRIMAL_ASPECTS[i].toUpperCase(java.util.Locale.ROOT));
            }
            manaAvailable = true;
        } catch (Throwable t) {
            manaAvailable = false;
        }
        return manaAvailable;
    }

    // endregion mana beans

    // region aspect api

    private static boolean aspectApiChecked = false;
    private static boolean aspectApiAvailable = false;
    private static Method aspectGetAspect;
    private static Method aspectGetColor;
    private static Method aspectGetComponents;
    private static Method aspectGetTag;
    private static Method registerObjectTag;

    private static boolean initAspectApi() {
        if (aspectApiChecked) return aspectApiAvailable;
        aspectApiChecked = true;
        try {
            if (!init()) return false;
            aspectGetAspect = aspectClass.getMethod("getAspect", String.class);
            aspectGetColor = aspectClass.getMethod("getColor");
            aspectGetComponents = aspectClass.getMethod("getComponents");
            aspectGetTag = aspectClass.getMethod("getTag");
            Class<?> thaumcraftApi = Class.forName("thaumcraft.api.ThaumcraftApi");
            registerObjectTag = thaumcraftApi.getMethod("registerObjectTag", ItemStack.class, aspectListClass);
            aspectListCtor = aspectListClass.getConstructor();
            aspectApiAvailable = true;
        } catch (Throwable t) {
            aspectApiAvailable = false;
        }
        return aspectApiAvailable;
    }

    /** Tags of every aspect currently registered, in the map's iteration order. Empty when Thaumcraft is absent. */
    public static List<String> getAspectTags() {
        if (!initAspectApi()) return Collections.emptyList();
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> map = (Map<String, Object>) aspectMapField.get(null);
            if (map == null || map.isEmpty()) return Collections.emptyList();
            return new ArrayList<>(map.keySet());
        } catch (Throwable t) {
            return Collections.emptyList();
        }
    }

    /** The aspect registered under {@code tag}, or null when Thaumcraft is absent or the tag is unknown. */
    public static Object getAspect(String tag) {
        if (tag == null || !initAspectApi()) return null;
        try {
            return aspectGetAspect.invoke(null, tag);
        } catch (Throwable t) {
            return null;
        }
    }

    /** The 24-bit RGB colour Thaumcraft uses for this aspect. */
    public static int getAspectColor(Object aspect) {
        if (aspect == null || !initAspectApi()) return 0xFFFFFF;
        try {
            return (Integer) aspectGetColor.invoke(aspect);
        } catch (Throwable t) {
            return 0xFFFFFF;
        }
    }

    /** Tags of the two components of a compound aspect, or an empty array for a primal aspect. */
    public static String[] getAspectComponentTags(Object aspect) {
        if (aspect == null || !initAspectApi()) return new String[0];
        try {
            Object[] components = (Object[]) aspectGetComponents.invoke(aspect);
            if (components == null || components.length == 0) return new String[0];
            String[] tags = new String[components.length];
            int count = 0;
            for (Object component : components) {
                if (component == null) continue;
                String tag = (String) aspectGetTag.invoke(component);
                if (tag != null && !tag.isEmpty()) tags[count++] = tag;
            }
            String[] trimmed = new String[count];
            System.arraycopy(tags, 0, trimmed, 0, count);
            return trimmed;
        } catch (Throwable t) {
            return new String[0];
        }
    }

    /**
     * Tags {@code stack} with one aspect so the Thaumometer shows it and the Alchemical Furnace burns it into essentia.
     *
     * @return true when the tag was registered
     */
    public static boolean registerObjectTag(ItemStack stack, Object aspect, int amount) {
        if (stack == null || aspect == null || !initAspectApi()) return false;
        try {
            Object list = aspectListCtor.newInstance();
            listAdd.invoke(list, aspect, amount);
            registerObjectTag.invoke(null, stack, list);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    // endregion aspect api
}
