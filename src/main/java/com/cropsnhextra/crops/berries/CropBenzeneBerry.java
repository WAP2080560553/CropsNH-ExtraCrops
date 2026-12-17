package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Benzene berry crop.
 *
 * <p>
 * Benzene is the aromatic the pack builds its whole plastics and nitro chain on, and its usual source is the oil
 * distillation tower, several steps up from a raw fuel. A crop that produces it directly is therefore worth more than
 * the other berries here, but not so much more that it should leave the oil berry's tier: the breeder recipe is what
 * gates it, not the growth time.
 *
 * <p>
 * GregTech colours benzene almost black (0x1A1A1A). The seed tint keeps that darkness but lifts it slightly, because a
 * tint that dark would render the seed as a featureless silhouette.
 */
public class CropBenzeneBerry extends ExtraCropBaseBerry {

    public CropBenzeneBerry() {
        super(
            "benzeneBerry",
            ExtraMaterialLeafVariants.benzeneBerry,
            new Color(0x2E2E2E),
            new Color(0x555555),
            2,
            VoltageIndex.LV);
    }
}
