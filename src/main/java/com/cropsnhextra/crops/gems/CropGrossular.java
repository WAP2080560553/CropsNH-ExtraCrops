package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;

/**
 * Grossular crop.
 *
 * <p>
 * Grossular is the green garnet, and the base mod already has a garnet crop covering the red and yellow varieties. This
 * one deliberately reuses the same sub-soil family so a player who already built a garnet line can extend it instead of
 * starting a second one.
 */
public class CropGrossular extends ExtraCropBaseGem {

    public CropGrossular() {
        super(
            "grossular",
            Materials.Grossular,
            ExtraSubSoils.grossular,
            new Color(0x4E8B3A),
            new Color(0xA8D98A));

        this.addLikedBiomes(BiomeDictionary.Type.MESA, BiomeDictionary.Type.SANDY);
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
