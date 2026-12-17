package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Hydric sulfide berry crop.
 *
 * <p>
 * Hydric sulfide is the sulphur gas of the oil line: the desulphurisation step that the two refinery fuel berries
 * already point at. It is bred from thiosulfine and the hydrogen berry.
 */
public class CropHydricSulfideBerry extends ExtraCropBaseBerry {

    public CropHydricSulfideBerry() {
        super(
            "hydricSulfideBerry",
            ExtraMaterialLeafVariants.hydricSulfideBerry,
            new Color(0x49DFB9),
            new Color(0x8AEAD2),
            2,
            VoltageIndex.LV);
    }
}
