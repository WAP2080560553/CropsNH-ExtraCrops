package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Plutonium crop.
 *
 * <p>
 * Grows on a plutonium block and drops four plutonium leaves. It is bred from the uranium crop and the cinderpearl,
 * the reactor fuel and the heat of the reactor. EV, the second of the nuclear metals.
 */
public class CropPlutonium extends ExtraCropBaseMineral {

    public CropPlutonium() {
        super(
            "plutonium",
            Materials.Plutonium,
            ExtraMaterialLeafVariants.plutoniumLeaf,
            ExtraSubSoils.plutonium,
            new Color(0xF03232),
            new Color(0xF7A5A5),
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
