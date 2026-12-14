package com.cropsnhextra.crops.gems;

import java.awt.Color;

import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSubSoilTypes;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

/**
 * Grossular crop.
 *
 * <p>
 * Grossular is the green garnet, and the base mod already has a garnet crop covering the red and yellow varieties. This
 * one grows on plain stone rather than on a grossular block, and its harvest is two crushed grossular ores rather than
 * the usual dust and gem.
 */
public class CropGrossular extends ExtraCropBaseGem {

    public CropGrossular() {
        super(
            "grossular",
            Materials.Grossular,
            CropsNHSubSoilTypes.stone,
            new Color(0x4E8B3A),
            new Color(0xA8D98A),
            false);

        // Two crushed grossular ore per harvest, always. The base drop table uses ten-thousandths, so 100_00 is 100 %.
        boolean crushed = ExtraCropUtils.addDrop(
            this,
            GTOreDictUnificator.get(OrePrefixes.crushed, Materials.Grossular, 2L),
            100_00);
        warnIfNoDrops("grossular", crushed);

        this.addLikedBiomes(BiomeDictionary.Type.MESA, BiomeDictionary.Type.SANDY);
    }

    /**
     * Always drop: grossular no longer uses the tier-based drop multiplier, so a harvest gives its two crushed ore
     * rather than sometimes nothing.
     */
    @Override
    public float getDropChance() {
        return 1.0f;
    }

    @Override
    public int getTier() {
        return 7;
    }

    @Override
    public int getGrowthDuration() {
        return 850;
    }
}
