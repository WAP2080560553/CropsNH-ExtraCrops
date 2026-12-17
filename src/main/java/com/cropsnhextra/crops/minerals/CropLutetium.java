package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Lutetium crop. Grows on a lutetium block and drops four lutetium leaves. Bred from the rare earth crop and the cinderpearl, the ZPM rare earth metal.
 */
public class CropLutetium extends ExtraCropBaseMineral {

    public CropLutetium() {
        super(
            "lutetium",
            Materials.Lutetium,
            ExtraMaterialLeafVariants.lutetiumLeaf,
            ExtraSubSoils.lutetium,
            new Color(0xBC3EC7),
            new Color(0xDD9EE3),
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
