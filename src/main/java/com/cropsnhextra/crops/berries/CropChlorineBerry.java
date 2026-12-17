package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Chlorine berry crop.
 *
 * <p>
 * Chlorine is the most useful of the three for a mid game player: it is the input to every titanium and every
 * polytetrafluoroethylene chain, and both of those are notorious for eating chlorine faster than a salt electrolysis
 * line can produce it. That is what the crop is for.
 *
 * <p>
 * The seed colours are GregTech's {@code Dyes.dyeCyan}, which is what the {@code Materials.Chlorine} entry uses.
 */
public class CropChlorineBerry extends ExtraCropBaseBerry {

    public CropChlorineBerry() {
        super(
            "chlorineBerry",
            ExtraMaterialLeafVariants.chlorineBerry,
            new Color(0x0E7A7A),
            new Color(0x2BB5B5),
            8,
            VoltageIndex.LV);
    }
}
