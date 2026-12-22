package com.cropsnhextra.farming.requirements;

import net.minecraft.world.World;

import org.apache.commons.lang3.tuple.Pair;

import com.cropsnhextra.crops.ExtraSoils;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.IWorldGrowthRequirement;

/**
 * Requires a GregTech battery buffer of a given voltage tier directly below the soil (two blocks below the crop stick)
 * for the crop to grow.
 *
 * <p>
 * The battery berry crops grow on plain dirt/grass (so the crop sticks can be placed normally); the battery buffer sits
 * under the dirt block instead. Because the buffer is identified through its tile entity, this requirement is
 * world-only: the industrial farm and the crop breeder ignore it (they only evaluate {@code IMachineGrowthRequirement}
 * implementations), so battery berries cannot be grown there without a battery buffer.
 */
public class BatteryBoxGrowthRequirement implements IWorldGrowthRequirement {

    private final int voltageIndex;
    private final Pair<String, String[]> unlocalizedDesc;
    private final Pair<String, String[]> unlocalizedDescNEI;

    public BatteryBoxGrowthRequirement(int voltageIndex) {
        this.voltageIndex = voltageIndex;
        String tier = ExtraSoils.tierName(voltageIndex);
        this.unlocalizedDesc = Pair.of("cropsnhextra_growthReq.batteryBox", new String[] { tier });
        this.unlocalizedDescNEI = Pair.of("cropsnhextra_growthReq.batteryBox.nei", new String[] { tier });
    }

    public int getVoltageIndex() {
        return this.voltageIndex;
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
        return ExtraSoils.hasBatteryBoxBelow(world, x, y, z, this.voltageIndex);
    }

    @Override
    public boolean onlyPreventsHarvest() {
        return false;
    }
}
