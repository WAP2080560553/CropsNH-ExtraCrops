package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Oriharukon crop. Grows on an oriharukon block and drops four oriharukon leaves. Bred from the trinium crop and the vibrant alloy crop, the LuV alloy that closes the 0.0.15 chain.
 */
public class CropOriharukon extends ExtraCropBaseMineral {

    public CropOriharukon() {
        super(
            "oriharukon",
            Materials.Oriharukon,
            ExtraMaterialLeafVariants.oriharukonLeaf,
            ExtraSubSoils.oriharukon,
            new Color(0x677D68),
            new Color(0xB3BEB3),
            VoltageIndex.LuV);
    }

    @Override
    public int getTier() {
        return 14;
    }

    @Override
    public int getGrowthDuration() {
        return 2200;
    }
}
