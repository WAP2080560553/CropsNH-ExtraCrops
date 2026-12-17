package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Oxygen berry crop.
 *
 * <p>
 * Oxygen is the one gas of the three that a player can already get without any chemistry: it drops out of centrifuging
 * air and water, and a compressor turns it into a cell. The crop is therefore not a gate on progression, it is a way to
 * move oxygen production into the farm, which is why it sits at the same tier as the oil berry it descends from
 * instead of somewhere cheaper.
 *
 * <p>
 * The seed colours are near white rather than the pure white GregTech gives the gas, because the seed sprite is tinted
 * with them and a pure white tint shows no shading at all.
 */
public class CropOxygenBerry extends ExtraCropBaseBerry {

    public CropOxygenBerry() {
        super(
            "oxygenBerry",
            ExtraMaterialLeafVariants.oxygenBerry,
            new Color(0xF2F2F2),
            new Color(0xFFFFFF),
            8,
            VoltageIndex.LV);
    }
}
