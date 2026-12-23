package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-II, the UHV chemical reactor tier of GoodGenerator's naquadah fuel line. */
public class CropNaquadahFuelBerryMkII extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkII() {
        super(
            "naquadahFuelBerryMkII",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkII,
            new Color(0x651558),
            new Color(0xD742BE),
            2,
            VoltageIndex.UHV);
    }
}
