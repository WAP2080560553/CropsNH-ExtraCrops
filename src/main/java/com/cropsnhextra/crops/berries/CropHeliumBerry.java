package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Helium berry crop.
 *
 * <p>
 * Helium is a by-product: it falls out of centrifuging end stone, monazite and the noble gas mixture, all of which need
 * a decent chemical setup. A farm is a real alternative to that, so the berry is worth having, but it is not so valuable
 * that it should cost more than the oil berry's bracket to breed.
 *
 * <p>
 * GregTech draws helium as a saturated yellow (0xFFFF00); the seed tint is a duller gold so that the sprite does not
 * blow out to a flat yellow square.
 */
public class CropHeliumBerry extends ExtraCropBaseBerry {

    public CropHeliumBerry() {
        super(
            "heliumBerry",
            ExtraMaterialLeafVariants.heliumBerry,
            new Color(0xD9C13A),
            new Color(0xF5E97A),
            2,
            VoltageIndex.LV);
    }
}
