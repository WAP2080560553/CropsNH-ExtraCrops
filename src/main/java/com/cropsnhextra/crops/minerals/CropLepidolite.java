package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Lepidolite crop.
 *
 * <p>
 * Lepidolite is the lithium mica, so it is a sibling of Spodumene and shares its tier. Having both keeps the lithium
 * line from depending on a single crop once GregTech's ore generation settings are changed.
 */
public class CropLepidolite extends ExtraCropBaseMineral {

    public CropLepidolite() {
        super(
            "lepidolite",
            Materials.Lepidolite,
            ExtraMaterialLeafVariants.lepidoliteLeaf,
            ExtraSubSoils.lepidolite,
            new Color(0xC8A8D8),
            new Color(0xE8D0F0),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.MAGICAL);
    }

    @Override
    public int getTier() {
        return 5;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }
}
