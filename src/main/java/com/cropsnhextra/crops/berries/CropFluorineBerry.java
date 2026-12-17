package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Fluorine berry.
 *
 * <p>
 * Fluorine is the HV member of the halogen line. Like the other gas berries it is a machine-only berry grown on the
 * oil soil, and one berry extracts into a bucket of fluorine in the fluid extractor. It is bred from the oil berry and
 * thiosulfine: the oil berry supplies the chemistry, and the sulfur flower stands in for the acid that fluorine is
 * roasted out of.
 */
public class CropFluorineBerry extends ExtraCropBaseBerry {

    public CropFluorineBerry() {
        super(
            "fluorineBerry",
            ExtraMaterialLeafVariants.fluorineBerry,
            new Color(0x7FC8E0),
            new Color(0xE8FAFF),
            2,
            VoltageIndex.HV);
    }
}
