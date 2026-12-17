package com.cropsnhextra.crops.gems;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.crops.ExtraSubSoils;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Certus quartz crop.
 *
 * <p>
 * Grows on a certus quartz block and drops four certus quartz leaves. A centrifuge turns one leaf into nine certus
 * quartz dust, the same route the base mod's crystals take.
 */
public class CropCertusQuartz extends ExtraCropBaseGem {

    public CropCertusQuartz() {
        super(
            "certusQuartz",
            Materials.CertusQuartz,
            ExtraMaterialLeafVariants.certusQuartzLeaf,
            ExtraSubSoils.certusQuartz,
            new Color(0xA8A8D0),
            new Color(0xE8E8FF),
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
