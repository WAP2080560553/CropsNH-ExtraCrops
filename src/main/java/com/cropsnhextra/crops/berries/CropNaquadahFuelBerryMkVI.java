package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-VI, the UXV tier of GoodGenerator's naquadah fuel line. */
public class CropNaquadahFuelBerryMkVI extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkVI() {
        super(
            "naquadahFuelBerryMkVI",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkVI,
            new Color(0x827017),
            new Color(0xE2CB5A),
            2,
            VoltageIndex.UXV);
    }
}
