package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * High cetane diesel berry crop.
 *
 * <p>
 * High cetane diesel (GregTech's nitro fuel) is the last step of this chain: it takes the tetranitromethane berry and
 * the diesel berry together, so it is the deepest recipe in the set.
 */
public class CropHighCetaneDieselBerry extends ExtraCropBaseBerry {

    public CropHighCetaneDieselBerry() {
        super(
            "highCetaneDieselBerry",
            ExtraMaterialLeafVariants.highCetaneDieselBerry,
            new Color(0xEA773E),
            new Color(0xF6C8B1),
            8,
            VoltageIndex.HV);
    }
}
