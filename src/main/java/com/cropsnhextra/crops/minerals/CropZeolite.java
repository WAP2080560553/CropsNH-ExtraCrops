package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Zeolite crop.
 *
 * <p>
 * Zeolite is a catalyst material for the chemical lines. It is the highest tier of this addon's mineral crops because
 * it only becomes relevant once a player already has oil processing up.
 */
public class CropZeolite extends ExtraCropBaseMineral {

    public CropZeolite() {
        super(
            "zeolite",
            Materials.Zeolite,
            ExtraMaterialLeafVariants.zeoliteLeaf,
            ExtraSubSoils.zeolite,
            new Color(0xD8E8E0),
            new Color(0xF8FFFC),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.BEACH);
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
