package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Uranium crop.
 *
 * <p>
 * Grows on a uranium block and drops four uranium leaves. It is bred from the neodymium crop and thiosulfine, the
 * rare earth line and the sulfur flower that stands in for the ore's chemistry. EV, the first of the nuclear metals.
 */
public class CropUranium extends ExtraCropBaseMineral {

    public CropUranium() {
        super(
            "uranium",
            Materials.Uranium,
            ExtraMaterialLeafVariants.uraniumLeaf,
            ExtraSubSoils.uranium,
            new Color(0x32F032),
            new Color(0xA8F7A8),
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
