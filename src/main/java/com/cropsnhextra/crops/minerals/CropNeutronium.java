package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Neutronium crop. Grows on a neutronium block and drops four neutronium leaves. Bred from the europium crop and the cinderpearl, the UV superdense metal.
 */
public class CropNeutronium extends ExtraCropBaseMineral {

    public CropNeutronium() {
        super(
            "neutronium",
            Materials.Neutronium,
            ExtraMaterialLeafVariants.neutroniumLeaf,
            ExtraSubSoils.neutronium,
            new Color(0xFAFAFA),
            new Color(0xFCFCFC),
            VoltageIndex.UV);
    }

    @Override
    public int getTier() {
        return 18;
    }

    @Override
    public int getGrowthDuration() {
        return 2600;
    }
}
