package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Cryolite crop.
 *
 * <p>
 * Cryolite is the aluminium electrolysis flux, which makes this crop the one that matters most for an early aluminium
 * chain. It is placed above Borax because the flux is only useful once a player already has a blast furnace.
 */
public class CropCryolite extends ExtraCropBaseMineral {

    public CropCryolite() {
        super(
            "cryolite",
            Materials.Cryolite,
            ExtraMaterialLeafVariants.cryoliteLeaf,
            ExtraSubSoils.cryolite,
            new Color(0xC8DCE8),
            new Color(0xF0F8FF),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.COLD, BiomeDictionary.Type.MOUNTAIN);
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
