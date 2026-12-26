package com.cropsnhextra.farming.requirements;

import net.minecraft.world.World;

import org.apache.commons.lang3.tuple.Pair;

import com.cropsnhextra.crops.ExtraCircuitAssemblers;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IWorldGrowthRequirement;

/**
 * Requires a Nanochip Assembly Complex controller directly below the sand (two blocks below the crop stick) for UMV
 * and higher circuit board crops to grow.
 */
public class NanochipAssemblyComplexGrowthRequirement implements IWorldGrowthRequirement {

    private static final Pair<String, String[]> UNLOCALIZED_DESC = Pair.of(
        "cropsnhextra_growthReq.nanochipAssemblyComplex",
        new String[0]);
    private static final Pair<String, String[]> UNLOCALIZED_DESC_NEI = Pair.of(
        "cropsnhextra_growthReq.nanochipAssemblyComplex.nei",
        new String[0]);

    @Override
    public Pair<String, String[]> getUnlocalizedDescription() {
        return UNLOCALIZED_DESC;
    }

    @Override
    public Pair<String, String[]> getUnlocalizedDescriptionForNEI() {
        return UNLOCALIZED_DESC_NEI;
    }

    @Override
    public boolean canGrow(World world, ICropStickTile tile, int x, int y, int z) {
        return ExtraCircuitAssemblers.hasNanochipAssemblyComplexBelow(world, x, y, z);
    }

    @Override
    public boolean onlyPreventsHarvest() {
        return false;
    }
}
