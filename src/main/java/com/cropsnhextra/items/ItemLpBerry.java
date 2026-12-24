package com.cropsnhextra.items;

import java.util.List;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

import com.cropsnhextra.reference.ExtraReference;
import com.cropsnhextra.utility.BloodMagicCompat;

import com.gtnewhorizon.cropsnh.creativetab.CropsNHTab;

/**
 * The LP berry dropped by the LP berry crop.
 *
 * <p>
 * It is a plain item rather than an {@code ItemFood} and does not implement AppleCore's edible interface, so Hunger
 * Overhaul and Spice of Life do not treat it as food: they never touch its eating speed and it restores no hunger or
 * saturation. Eating it adds {@value #LP_PER_BERRY} LP to the player's soul network through
 * {@link BloodMagicCompat#addLp}, and every berry the player has eaten lengthens the next one's use duration.
 */
public class ItemLpBerry extends Item {

    public static final int LP_PER_BERRY = 1000;
    /** Use duration of the first berry, in ticks (vanilla food uses 32). */
    public static final int BASE_USE_DURATION = 32;
    /** Extra use duration added for every berry already eaten, in ticks. */
    public static final int DURATION_PER_BERRY = 16;
    /** Upper bound of the use duration, in ticks (30 seconds). */
    public static final int MAX_USE_DURATION = 600;

    private static final String EATEN_NBT_KEY = ExtraReference.MOD_ID + ":lpBerryEaten";

    public ItemLpBerry() {
        this.setUnlocalizedName(ExtraReference.MOD_ID + ".lpBerry");
        this.setTextureName(ExtraReference.MOD_ID + ":lpBerry");
        this.setCreativeTab(CropsNHTab.cropsNHTab);
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.eat;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return BASE_USE_DURATION;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        player.setItemInUse(stack, useDurationFor(player));
        return stack;
    }

    @Override
    public ItemStack onEaten(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            int added = BloodMagicCompat.addLp(player, LP_PER_BERRY);
            if (added > 0) {
                setEatenCount(player, getEatenCount(player) + 1);
                --stack.stackSize;
            }
        }
        player.playSound("random.burp", 0.5F, world.rand.nextFloat() * 0.1F + 0.9F);
        return stack;
    }

    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add(StatCollector.translateToLocal("item.cropsnhextra.lpBerry.tooltip.1"));
        list.add(StatCollector.translateToLocal("item.cropsnhextra.lpBerry.tooltip.2"));
    }

    /** Use duration in ticks for the player's next LP berry. */
    public static int useDurationFor(EntityPlayer player) {
        long duration = BASE_USE_DURATION + (long) DURATION_PER_BERRY * getEatenCount(player);
        return (int) Math.min(MAX_USE_DURATION, duration);
    }

    /** Number of LP berries the player has eaten so far, stored in persisted player data. */
    public static int getEatenCount(EntityPlayer player) {
        NBTTagCompound persisted = player.getEntityData().getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG);
        return persisted.getInteger(EATEN_NBT_KEY);
    }

    private static void setEatenCount(EntityPlayer player, int count) {
        NBTTagCompound persisted = player.getEntityData().getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG);
        persisted.setInteger(EATEN_NBT_KEY, count);
    }
}
