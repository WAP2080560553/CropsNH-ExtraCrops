package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Xenon berry crop.
 *
 * <p>
 * Xenon is a BartWorks {@code Werkstoff}, and in this pack it is the noble gas the plasma and ion thruster lines want.
 * It comes out of air separation alongside krypton, so the crop sits in the same bracket as the other noble gases.
 *
 * <p>
 * BartWorks gives xenon the RGBA triple (20, 57, 127), a deep indigo. The seed colours lighten it a little, because at
 * its native lightness the tint would hide the seed's own highlights.
 */
public class CropXenonBerry extends ExtraCropBaseBerry {

    public CropXenonBerry() {
        super(
            "xenonBerry",
            ExtraMaterialLeafVariants.xenonBerry,
            new Color(0x2B4A82),
            new Color(0x5476B0),
            2,
            VoltageIndex.EV);
    }
}
