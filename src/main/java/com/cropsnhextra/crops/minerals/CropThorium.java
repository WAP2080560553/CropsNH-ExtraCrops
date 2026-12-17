package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Thorium crop.
 *
 * <p>
 * Grows on a thorium block and drops four thorium leaves. It is bred from the neodymium crop and the salty root, the
 * rare earth line and the salt of the monazite sands thorium comes from. EV, the third of the nuclear metals.
 */
public class CropThorium extends ExtraCropBaseMineral {

    public CropThorium() {
        super(
            "thorium",
            Materials.Thorium,
            ExtraMaterialLeafVariants.thoriumLeaf,
            ExtraSubSoils.thorium,
            new Color(0x3C3C3C),
            new Color(0x8C8C8C),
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
