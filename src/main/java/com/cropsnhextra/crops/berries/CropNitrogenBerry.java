package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Nitrogen berry crop.
 *
 * <p>
 * Nitrogen is available very early: an air centrifuge gives it at ULV, and a compressor turns it into the cells the
 * chemical chain needs. Like oxygen, the crop is not a progression gate, it is a way to move nitrogen production into a
 * farm, so it keeps the oil berry's tier.
 *
 * <p>
 * GregTech draws nitrogen as a light cyan (0x96C8), and the seed tint follows it at a lower lightness so the sprite
 * keeps its shading.
 */
public class CropNitrogenBerry extends ExtraCropBaseBerry {

    public CropNitrogenBerry() {
        super(
            "nitrogenBerry",
            ExtraMaterialLeafVariants.nitrogenBerry,
            new Color(0x6FA8C8),
            new Color(0x9ED2EA),
            2,
            VoltageIndex.LV);
    }
}
