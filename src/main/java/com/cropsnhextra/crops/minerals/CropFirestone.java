package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.crops.ExtraSubSoils;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Firestone crop.
 *
 * <p>
 * Grows on a firestone block and drops four firestone leaves. Firestone is the volcanic mineral from the nether, so
 * the crop is bred from the cinderpearl and the oil berry.
 */
public class CropFirestone extends ExtraCropBaseMineral {

    public CropFirestone() {
        super(
            "firestone",
            Materials.Firestone,
            ExtraMaterialLeafVariants.firestoneLeaf,
            ExtraSubSoils.firestone,
            new Color(0xA01808),
            new Color(0xFF6040),
            VoltageIndex.LV);
    }

    @Override
    public int getTier() {
        return 4;
    }

    @Override
    public int getGrowthDuration() {
        return 1000;
    }
}
