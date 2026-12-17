package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Naquadria crop. Grows on a naquadria block and drops four naquadria leaves. Bred from the naquadah crop and the star wart, the ZPM descendant of the naquadah line.
 */
public class CropNaquadria extends ExtraCropBaseMineral {

    public CropNaquadria() {
        super(
            "naquadria",
            Materials.Naquadria,
            ExtraMaterialLeafVariants.naquadriaLeaf,
            ExtraSubSoils.naquadria,
            new Color(0x1E1E1E),
            new Color(0x8E8E8E),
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
