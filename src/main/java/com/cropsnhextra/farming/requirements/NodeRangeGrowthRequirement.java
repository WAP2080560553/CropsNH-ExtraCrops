package com.cropsnhextra.farming.requirements;

import static com.gtnewhorizon.gtnhlib.util.numberformatting.NumberFormatUtil.formatNumber;

import net.minecraft.world.World;

import org.apache.commons.lang3.tuple.Pair;

import com.cropsnhextra.utility.ThaumcraftCompat;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IWorldGrowthRequirement;

/**
 * Requires a Thaumcraft aura node within a given radius for the crop to grow.
 *
 * <p>
 * Used by the Vis wheat, which is the crop form of the Vis bee: a Vis bee needs a node within 75 blocks of its housing
 * to do its work. The node does not need to be visible or charged; it only has to exist in the loaded world near the
 * crop stick. When Thaumcraft is absent the requirement always fails, so a Vis seed cannot be grown in a pack without
 * Thaumcraft rather than silently growing without its flavour.
 */
public class NodeRangeGrowthRequirement implements IWorldGrowthRequirement {

    private final Pair<String, String[]> unlocalizedDesc;
    private final Pair<String, String[]> unlocalizedDescNEI;
    private final int range;

    public NodeRangeGrowthRequirement(int range) {
        this.range = range;
        this.unlocalizedDesc = Pair
            .of("cropsnhextra_growthReq.nodeRange", new String[] { formatNumber(this.range) });
        this.unlocalizedDescNEI = Pair
            .of("cropsnhextra_growthReq.nodeRange.nei", new String[] { formatNumber(this.range) });
    }

    public int getRange() {
        return this.range;
    }

    @Override
    public Pair<String, String[]> getUnlocalizedDescription() {
        return this.unlocalizedDesc;
    }

    @Override
    public Pair<String, String[]> getUnlocalizedDescriptionForNEI() {
        return this.unlocalizedDescNEI;
    }

    @Override
    public boolean canGrow(World world, ICropStickTile tile, int x, int y, int z) {
        return ThaumcraftCompat.hasNodeNearby(world, x, y, z, this.range);
    }

    @Override
    public boolean onlyPreventsHarvest() {
        return false;
    }
}
