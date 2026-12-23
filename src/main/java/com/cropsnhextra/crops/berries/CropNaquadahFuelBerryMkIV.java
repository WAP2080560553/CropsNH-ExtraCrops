package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-IV, the UMV tier of GoodGenerator's naquadah fuel line. */
public class CropNaquadahFuelBerryMkIV extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkIV() {
        super(
            "naquadahFuelBerryMkIV",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkIV,
            new Color(0x185662),
            new Color(0x3BB6CE),
            2,
            VoltageIndex.UMV);
    }
}
