package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Topaz crop.
 *
 * <p>
 * Topaz shares the tier of the base mod's Sapphire and Rubyne, so it is a peer of the existing gem crops rather than a
 * shortcut around them.
 */
public class CropTopaz extends ExtraCropBaseGem {

    public CropTopaz() {
        super(
            "topaz",
            Materials.Topaz,
            ExtraMaterialLeafVariants.topazLeaf,
            ExtraSubSoils.topaz,
            new Color(0xD9A520),
            new Color(0xFFD966),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.SANDY);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }
}
