package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-V, the UMV tier of GoodGenerator's naquadah fuel line. */
public class CropNaquadahFuelBerryMkV extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkV() {
        super(
            "naquadahFuelBerryMkV",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkV,
            new Color(0x15473F),
            new Color(0x30A692),
            2,
            VoltageIndex.UMV);
    }
}
