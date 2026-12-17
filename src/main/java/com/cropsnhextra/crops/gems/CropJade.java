package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Jade crop.
 *
 * <p>
 * Jade has no GregTech ore of its own; it drops from small ores in the End and the Twilight Forest, which is why this
 * crop is placed at the same tier as the base mod's End stone lilies rather than lower.
 */
public class CropJade extends ExtraCropBaseGem {

    public CropJade() {
        super(
            "jade",
            Materials.Jade,
            ExtraMaterialLeafVariants.jadeLeaf,
            ExtraSubSoils.jade,
            new Color(0x4F9A5C),
            new Color(0x9CD9A0),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.MAGICAL);
    }

    @Override
    public int getTier() {
        return 9;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
