package com.cropsnhextra.crops.gems;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.crops.ExtraSubSoils;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Fluix crop.
 *
 * <p>
 * Grows on a fluix block and drops four fluix leaves. Fluix is the Applied Energistics alloy of certus quartz, redstone
 * and quartz, so the crop is bred from certus quartz and the star wart.
 */
public class CropFluix extends ExtraCropBaseGem {

    public CropFluix() {
        super(
            "fluix",
            Materials.Fluix,
            ExtraMaterialLeafVariants.fluixLeaf,
            ExtraSubSoils.fluix,
            new Color(0x8B5CF6),
            new Color(0xC4B5FD),
            VoltageIndex.MV);
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }
}
