package com.cropsnhextra.farming.requirements;

import net.minecraft.world.World;

import org.apache.commons.lang3.tuple.Pair;

import com.cropsnhextra.crops.ExtraCircuitAssemblers;
import com.cropsnhextra.crops.ExtraSoils;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IWorldGrowthRequirement;

/**
 * Requires a GregTech circuit assembler of at least a given voltage tier directly below the sand (two blocks below the
 * crop stick) for the crop to grow.
 *
 * <p>
 * The assembler's tier is the highest circuit board tier that can be planted above it: an MV circuit assembler grows
 * MV, LV and ULV boards, an HV assembler grows HV and below, and so on. There is no ULV circuit assembler, so ULV
 * boards need at least an LV assembler.
 */
public class CircuitAssemblerGrowthRequirement implements IWorldGrowthRequirement {

    private final int boardTier;
    private final int minAssemblerTier;
    private final Pair<String, String[]> unlocalizedDesc;
    private final Pair<String, String[]> unlocalizedDescNEI;

    public CircuitAssemblerGrowthRequirement(int boardTier) {
        this.boardTier = boardTier;
        this.minAssemblerTier = ExtraCircuitAssemblers.getMinAssemblerTier(boardTier);
        String tier = ExtraSoils.tierName(this.minAssemblerTier);
        this.unlocalizedDesc = Pair.of("cropsnhextra_growthReq.circuitAssembler", new String[] { tier });
        this.unlocalizedDescNEI = Pair.of("cropsnhextra_growthReq.circuitAssembler.nei", new String[] { tier });
    }

    public int getBoardTier() {
        return this.boardTier;
    }

    public int getMinAssemblerTier() {
        return this.minAssemblerTier;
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
        return ExtraCircuitAssemblers.hasCircuitAssemblerBelow(world, x, y, z, this.boardTier);
    }

    @Override
    public boolean onlyPreventsHarvest() {
        return false;
    }
}
