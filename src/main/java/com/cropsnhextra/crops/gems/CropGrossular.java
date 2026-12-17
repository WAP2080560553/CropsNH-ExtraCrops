package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.gtnewhorizon.cropsnh.api.CropsNHSubSoilTypes;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Grossular crop.
 *
 * <p>
 * Grossular is the green garnet, and the base mod already has a garnet crop covering the red and yellow varieties. This
 * one grows on plain stone rather than on a grossular block, and its harvest is four grossular leaves like the other
 * solid crops.
 */
public class CropGrossular extends ExtraCropBaseGem {

    public CropGrossular() {
        super(
            "grossular",
            Materials.Grossular,
            ExtraMaterialLeafVariants.grossularLeaf,
            CropsNHSubSoilTypes.stone,
            new Color(0x4E8B3A),
            new Color(0xA8D98A),
            VoltageIndex.MV);

        this.addLikedBiomes(BiomeDictionary.Type.MESA, BiomeDictionary.Type.SANDY);
    }

    /**
     * Always drop: grossular does not use the tier-based drop multiplier, so a harvest gives its leaves rather than
     * sometimes nothing.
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
