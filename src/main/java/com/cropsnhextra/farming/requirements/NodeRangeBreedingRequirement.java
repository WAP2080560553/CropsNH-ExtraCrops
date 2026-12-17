package com.cropsnhextra.farming.requirements;

import static com.gtnewhorizon.gtnhlib.util.numberformatting.NumberFormatUtil.formatNumber;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;


import com.cropsnhextra.utility.ThaumcraftCompat;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IMachineBreedingRequirement;
import com.gtnewhorizon.cropsnh.api.IWorldBreedingRequirement;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

/**
 * Requires a Thaumcraft aura node within a given radius for the mutation to happen.
 *
 * <p>
 * Implements both the in-world and the breeder side: a Rejuvenating wheat has to be bred next to a node in a plot or in
 * the crop breeder, mirroring the Rejuvenating bee which has to be bred within 25 blocks of a node.
 */
public class NodeRangeBreedingRequirement implements IWorldBreedingRequirement, IMachineBreedingRequirement {

    private final int range;

    public NodeRangeBreedingRequirement(int range) {
        this.range = range;
    }

    public int getRange() {
        return this.range;
    }

    @Override
    public boolean canBreed(ArrayList<ICropCard> parents, World world, ICropStickTile tile, int x, int y, int z) {
        return ThaumcraftCompat.hasNodeNearby(world, x, y, z, this.range);
    }

    @Override
    public boolean canBreed(ArrayList<ICropCard> parents, IGregTechTileEntity te, ItemStack[] catalysts,
        int[] consumptionTracker) {
        return ThaumcraftCompat.hasNodeNearby(te.getWorld(), te.getXCoord(), te.getYCoord(), te.getZCoord(), this.range);
    }

    @Override
    public List<ItemStack> getMachineOnlyCatalystsForNEI() {
        return null;
    }

    @Override
    public String getDescription() {
        return StatCollector.translateToLocalFormatted(
            "cropsnhextra_breedingReq.nodeRange",
            formatNumber(this.range));
    }

    @Override
    public String getDescriptionForMutationDump() {
        return StatCollector.translateToLocalFormatted(
            "cropsnhextra_breedingReq.nodeRange",
            formatNumber(this.range));
    }
}
