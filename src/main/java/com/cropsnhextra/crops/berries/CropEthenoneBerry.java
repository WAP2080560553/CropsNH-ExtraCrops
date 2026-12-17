package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Ethenone berry crop.
 *
 * <p>
 * Ethenone (ketene) is the dehydration product of acetic acid, so its parents are the sulfuric acid berry and the
 * acetic acid berry.
 */
public class CropEthenoneBerry extends ExtraCropBaseBerry {

    public CropEthenoneBerry() {
        super(
            "ethenoneBerry",
            ExtraMaterialLeafVariants.ethenoneBerry,
            new Color(0xF434A4),
            new Color(0xFDDDF0),
            8,
            VoltageIndex.MV);
    }
}
