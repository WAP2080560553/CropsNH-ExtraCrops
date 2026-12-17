package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Sunnarium crop.
 *
 * <p>
 * Grows on a sunnarium block and drops four sunnarium leaves. Sunnarium is the glowing alloy of the energetic chain, so
 * it is bred from the energetic alloy crop and the glowflower. EV, and the sibling of energetic alloy's other HV
 * descendant.
 */
public class CropSunnarium extends ExtraCropBaseMineral {

    public CropSunnarium() {
        super(
            "sunnarium",
            Materials.Sunnarium,
            ExtraMaterialLeafVariants.sunnariumLeaf,
            ExtraSubSoils.sunnarium,
            new Color(0xFFFF00),
            new Color(0xFFFFA8),
            VoltageIndex.EV);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }
}
