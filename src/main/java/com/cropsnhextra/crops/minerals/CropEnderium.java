package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Enderium crop.
 *
 * <p>
 * Grows on an enderium block and drops four enderium leaves. It is bred from the vibrant alloy crop and the enderbloom,
 * the alloy chain and the End flower that gives enderium its name. EV, the last of the alloy line.
 */
public class CropEnderium extends ExtraCropBaseMineral {

    public CropEnderium() {
        super(
            "enderium",
            Materials.Enderium,
            ExtraMaterialLeafVariants.enderiumLeaf,
            ExtraSubSoils.enderium,
            new Color(0x599187),
            new Color(0xA9D2CC),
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
