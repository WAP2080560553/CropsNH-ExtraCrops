package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Pyrotheum crop.
 *
 * <p>
 * Blazing pyrotheum is a dust only material with no block form, so the crop has no sub-soil requirement and grows on
 * plain stone. A harvest drops four pyrotheum leaves, each of which centrifuges into nine dust. It is bred from the
 * cinderpearl and thiosulfine, the two fire and sulfur flowers that stand in for its recipe.
 */
public class CropPyrotheum extends ExtraCropBaseMineral {

    public CropPyrotheum() {
        super(
            "pyrotheum",
            Materials.Pyrotheum,
            ExtraMaterialLeafVariants.pyrotheumLeaf,
            null,
            new Color(0xFF8000),
            new Color(0xFFD080),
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
