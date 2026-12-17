package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Sulfuric acid berry crop.
 *
 * <p>
 * Sulfuric acid is bred from the oxygen berry and the hydric sulfide berry: the two halves of the acid are already
 * crops by the time this one is reachable.
 */
public class CropSulfuricAcidBerry extends ExtraCropBaseBerry {

    public CropSulfuricAcidBerry() {
        super(
            "sulfuricAcidBerry",
            ExtraMaterialLeafVariants.sulfuricAcidBerry,
            new Color(0xBF3EEA),
            new Color(0xDD9AF4),
            8,
            VoltageIndex.LV);
    }
}
