package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Cryotheum crop.
 *
 * <p>
 * Gelid cryotheum is a dust only material with no block form, so the crop has no sub-soil requirement and grows on
 * plain stone. A harvest drops four cryotheum leaves, each of which centrifuges into nine dust. It is bred from the
 * snowbell and salty root, the cold and the salt that stand in for its recipe.
 */
public class CropCryotheum extends ExtraCropBaseMineral {

    public CropCryotheum() {
        super(
            "cryotheum",
            Materials.Cryotheum,
            ExtraMaterialLeafVariants.cryotheumLeaf,
            null,
            new Color(0x0094CB),
            new Color(0xA6E4F7),
            VoltageIndex.HV);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
