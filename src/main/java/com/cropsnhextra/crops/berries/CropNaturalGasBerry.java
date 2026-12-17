package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Natural gas berry crop.
 *
 * <p>
 * Natural gas is the pack's first fuel gas: it comes out of a fluid rig or a distillery and goes straight into a
 * combustion generator. Farming it is therefore competing with a very cheap source, which is why it stays in the oil
 * berry's bracket rather than getting a tier of its own.
 *
 * <p>
 * GregTech draws the gas as white, and a pure white seed tint shows no shading, so the seed colours are a pale grey
 * instead: same hue, but far enough down in lightness that the sprite still reads as a seed.
 */
public class CropNaturalGasBerry extends ExtraCropBaseBerry {

    public CropNaturalGasBerry() {
        super(
            "naturalGasBerry",
            ExtraMaterialLeafVariants.naturalGasBerry,
            new Color(0xCFCFC4),
            new Color(0xEDEDE4),
            2,
            VoltageIndex.LV);
    }
}
