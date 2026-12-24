package com.cropsnhextra.items;

import java.util.List;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

import com.cropsnhextra.reference.ExtraReference;
import com.cropsnhextra.utility.BloodMagicCompat;

import com.gtnewhorizon.cropsnh.creativetab.CropsNHTab;

/**
 * The blood berry dropped by the blood berry crop.
 *
 * <p>
 * Using it while a Blood Altar is within Blood Magic's own altar range adds {@value #BLOOD_PER_USE} LP to the altar's
 * tank. One berry is consumed only when the altar actually accepted blood, so using it out of range or on a full altar
 * leaves the stack untouched.
 */
public class ItemBloodBerry extends Item {

    public static final int BLOOD_PER_USE = 1000;

    public ItemBloodBerry() {
        this.setUnlocalizedName(ExtraReference.MOD_ID + ".bloodBerry");
        this.setTextureName(ExtraReference.MOD_ID + ":bloodBerry");
        this.setCreativeTab(CropsNHTab.cropsNHTab);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (world.isRemote) return stack;
        if (!BloodMagicCompat.isAvailable()) return stack;
        Object altar = BloodMagicCompat.findAltar(world, player.posX, player.posY, player.posZ);
        if (altar == null) return stack;
        int added = BloodMagicCompat.fillAltar(altar, BLOOD_PER_USE);
        if (added <= 0) return stack;
        if (!player.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        world.playSoundEffect(player.posX, player.posY, player.posZ, "random.orb", 0.5F, 1.0F);
        return stack;
    }

    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add(StatCollector.translateToLocal("item.cropsnhextra.bloodBerry.tooltip"));
    }
}
