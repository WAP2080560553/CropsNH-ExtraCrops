package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Hydrogen berry crop.
 *
 * <p>
 * Hydrogen is the cheapest gas in GregTech that still has real uses, so the crop is not meant to be a shortcut past the
 * electrolyser; it is meant to feed the chemical reactor lines that want hydrogen in bulk and would rather have it from
 * a farm than from a dedicated electrolysis setup.
 *
 * <p>
 * The seed colours are GregTech's {@code Dyes.dyeBlue}, which is what the {@code Materials.Hydrogen} entry uses.
 */
public class CropHydrogenBerry extends ExtraCropBaseBerry {

    public CropHydrogenBerry() {
        super(
            "hydrogenBerry",
            ExtraMaterialLeafVariants.hydrogenBerry,
            new Color(0x1E3FA8),
            new Color(0x4C7BE0),
            8,
            VoltageIndex.LV);
    }
}
