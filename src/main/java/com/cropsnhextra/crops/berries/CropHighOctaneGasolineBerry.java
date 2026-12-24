package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * High octane gasoline berry crop.
 *
 * <p>
 * Mirrors the EV large chemical reactor recipe for high octane gasoline, so it is the first EV chemical berry.
 */
public class CropHighOctaneGasolineBerry extends ExtraCropBaseBerry {

    public CropHighOctaneGasolineBerry() {
        super(
            "highOctaneGasolineBerry",
            ExtraMaterialLeafVariants.highOctaneGasolineBerry,
            new Color(0xE05A1A),
            new Color(0xFFB07A),
            8,
            VoltageIndex.EV);
    }
}
