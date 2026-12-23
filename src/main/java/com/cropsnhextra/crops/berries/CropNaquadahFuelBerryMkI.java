package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-I, the fusion tier of GoodGenerator's naquadah fuel line. */
public class CropNaquadahFuelBerryMkI extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkI() {
        super(
            "naquadahFuelBerryMkI",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkI,
            new Color(0x38165A),
            new Color(0x853BCE),
            2,
            VoltageIndex.LuV);
    }
}
