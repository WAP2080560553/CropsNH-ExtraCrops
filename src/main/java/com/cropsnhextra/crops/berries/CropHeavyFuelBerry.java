package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Heavy fuel berry crop.
 *
 * <p>
 * The second of the two fuel berries and the lower-grade one. Heavy fuel is the bottom cut of the oil distillation
 * tower: it takes the same desulfurisation step light fuel does, but it is worth less per bucket and has fewer uses, so
 * its extraction is allowed to be the cheaper of the two.
 *
 * <p>
 * The seed colours are a dark red-brown, which is where heavy fuel sits between benzene's near-black and light fuel's
 * amber. They are deliberately not the donor's own stem brown: a seed tinted the same colour as the stalk it is drawn
 * with would lose the silhouette that tells a berry seed from any other.
 */
public class CropHeavyFuelBerry extends ExtraCropBaseBerry {

    public CropHeavyFuelBerry() {
        super(
            "heavyFuelBerry",
            ExtraMaterialLeafVariants.heavyFuelBerry,
            new Color(0x6E2B1C),
            new Color(0xA8543C),
            2,
            VoltageIndex.LV);
    }
}
