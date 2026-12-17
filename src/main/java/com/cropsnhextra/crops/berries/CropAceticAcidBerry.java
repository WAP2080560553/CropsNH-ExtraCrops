package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Acetic acid berry crop.
 *
 * <p>
 * Acetic acid is the one chemical berry whose mutation needs a catalyst: hydrogen berry plus oxygen berry would be
 * plain water, so the breeding recipe also consumes a dust of carbon, standing for the carbon chain of the acid.
 */
public class CropAceticAcidBerry extends ExtraCropBaseBerry {

    public CropAceticAcidBerry() {
        super(
            "aceticAcidBerry",
            ExtraMaterialLeafVariants.aceticAcidBerry,
            new Color(0x570A2A),
            new Color(0xE72373),
            2,
            VoltageIndex.MV);
    }
}
