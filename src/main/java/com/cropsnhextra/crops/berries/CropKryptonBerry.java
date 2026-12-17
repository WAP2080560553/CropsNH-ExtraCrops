package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Krypton berry crop.
 *
 * <p>
 * Like neon, krypton is a BartWorks {@code Werkstoff} rather than a GregTech {@code Materials} constant. It is a
 * by-product of air separation, which puts it in the same bracket as argon: worth farming, not worth a shortcut.
 *
 * <p>
 * BartWorks gives krypton the RGBA triple (177, 255, 50), a yellow-green. The seed colours keep the hue and pull the
 * lightness down so the sprite still shows its own shading.
 */
public class CropKryptonBerry extends ExtraCropBaseBerry {

    public CropKryptonBerry() {
        super(
            "kryptonBerry",
            ExtraMaterialLeafVariants.kryptonBerry,
            new Color(0x8FBF3A),
            new Color(0xC0E070),
            2,
            VoltageIndex.EV);
    }
}
