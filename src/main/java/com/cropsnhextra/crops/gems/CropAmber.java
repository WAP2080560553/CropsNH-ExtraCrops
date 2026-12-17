package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Amber crop.
 *
 * <p>
 * Amber is a fossil resin rather than a mined gem, so the crop is themed around forests and grows slightly faster than
 * the other gems of its tier.
 */
public class CropAmber extends ExtraCropBaseGem {

    public CropAmber() {
        super(
            "amber",
            Materials.Amber,
            ExtraMaterialLeafVariants.amberLeaf,
            ExtraSubSoils.amber,
            new Color(0xB87333),
            new Color(0xF0C060),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.FOREST, BiomeDictionary.Type.SWAMP);
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1000;
    }
}
