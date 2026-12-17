package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Spodumene crop.
 *
 * <p>
 * Spodumene is the primary lithium ore. Lithium gates the battery and coolant lines, so this crop sits at the same tier
 * as the base mod's own mid-game metal crops.
 */
public class CropSpodumene extends ExtraCropBaseMineral {

    public CropSpodumene() {
        super(
            "spodumene",
            Materials.Spodumene,
            ExtraMaterialLeafVariants.spodumeneLeaf,
            ExtraSubSoils.spodumene,
            new Color(0xD8D0B8),
            new Color(0xFFF8E0),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HILLS);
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
