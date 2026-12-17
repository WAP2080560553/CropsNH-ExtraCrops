package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Americium crop. Grows on an americium block and drops four americium leaves. Bred from the lutetium crop and the sulfur flower, the ZPM actinide of the nuclear line.
 */
public class CropAmericium extends ExtraCropBaseMineral {

    public CropAmericium() {
        super(
            "americium",
            Materials.Americium,
            ExtraMaterialLeafVariants.americiumLeaf,
            ExtraSubSoils.americium,
            new Color(0xC8C8C8),
            new Color(0xE3E3E3),
            VoltageIndex.ZPM);
    }

    @Override
    public int getTier() {
        return 16;
    }

    @Override
    public int getGrowthDuration() {
        return 2400;
    }
}
