package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Radon berry crop.
 *
 * <p>
 * Radon is a late-game radioactive gas: the pack gets it from uranium and plutonium processing, and it is what feeds
 * the radon loop in the fusion chain. A farm that produces it is genuinely useful, but it is still only a different way
 * to make an existing fluid, so the berry keeps the oil berry's tier instead of becoming a shortcut past the nuclear
 * line.
 *
 * <p>
 * GregTech draws radon as magenta (0xFF00FF). The seed colours are a muted purple so the sprite keeps its shading
 * instead of turning into a flat magenta blob.
 */
public class CropRadonBerry extends ExtraCropBaseBerry {

    public CropRadonBerry() {
        super(
            "radonBerry",
            ExtraMaterialLeafVariants.radonBerry,
            new Color(0x8E4C9E),
            new Color(0xC07FD1),
            2,
            VoltageIndex.EV);
    }
}
