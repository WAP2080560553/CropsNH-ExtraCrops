package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Neon berry crop.
 *
 * <p>
 * Neon is one of the four noble gases that GregTech does not define as a {@code Materials} constant; it lives in
 * BartWorks' {@code WerkstoffLoader} instead. That does not change how the crop behaves, only how the recipe loader
 * resolves the fluid it yields.
 *
 * <p>
 * BartWorks gives neon the RGBA triple (255, 7, 58), a bright red. The seed colours keep that hue but drop the
 * saturation and lightness, because a fully saturated red tint on a 16x16 sprite reads as a flat block of colour.
 */
public class CropNeonBerry extends ExtraCropBaseBerry {

    public CropNeonBerry() {
        super(
            "neonBerry",
            ExtraMaterialLeafVariants.neonBerry,
            new Color(0xB8354F),
            new Color(0xE36B85),
            2,
            VoltageIndex.EV);
    }
}
