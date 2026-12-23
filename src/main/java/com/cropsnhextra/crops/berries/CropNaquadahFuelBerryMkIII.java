package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseNaquadahFuelBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/** Naquadah Fuel Berry Mk-III, the first tier refined in the Naquadah Fuel Refinery. */
public class CropNaquadahFuelBerryMkIII extends ExtraCropBaseNaquadahFuelBerry {

    public CropNaquadahFuelBerryMkIII() {
        super(
            "naquadahFuelBerryMkIII",
            ExtraMaterialLeafVariants.naquadahFuelBerryMkIII,
            new Color(0x14205D),
            new Color(0x2D48D2),
            2,
            VoltageIndex.UHV);
    }
}
