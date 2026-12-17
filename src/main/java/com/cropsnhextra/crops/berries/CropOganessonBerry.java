package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Oganesson berry crop.
 *
 * <p>
 * Oganesson is the synthetic superheavy element, and in BartWorks it is a {@code Werkstoff} whose colour happens to be
 * identical to xenon's. It is the rarest of the gases here by a wide margin, which is why it is the last berry in the
 * list and why its breeder recipe uses the two most exotic parents of the set.
 *
 * <p>
 * The seed colours are deliberately a touch different from {@link CropXenonBerry}'s even though the two gases share an
 * RGBA value: two crops with identical seed tints would be indistinguishable in a seed analyzer's preview.
 */
public class CropOganessonBerry extends ExtraCropBaseBerry {

    public CropOganessonBerry() {
        super(
            "oganessonBerry",
            ExtraMaterialLeafVariants.oganessonBerry,
            new Color(0x3A3A6E),
            new Color(0x6E6EA8),
            2,
            VoltageIndex.UV);
    }
}
