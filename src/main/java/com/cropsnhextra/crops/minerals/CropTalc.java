package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Talc crop.
 *
 * <p>
 * Talc is a soft mineral used in GregTech's chemical chains. The crop is deliberately low tier so that the mineral is
 * reachable before a player has a centrifuge setup.
 */
public class CropTalc extends ExtraCropBaseMineral {

    public CropTalc() {
        super(
            "talc",
            Materials.Talc,
            ExtraMaterialLeafVariants.talcLeaf,
            ExtraSubSoils.talc,
            new Color(0xC0D8C0),
            new Color(0xE8F8E8),
            VoltageIndex.LV);
        this.addLikedBiomes(BiomeDictionary.Type.HILLS, BiomeDictionary.Type.PLAINS);
    }

    @Override
    public int getTier() {
        return 3;
    }

    @Override
    public int getGrowthDuration() {
        return 1000;
    }
}
