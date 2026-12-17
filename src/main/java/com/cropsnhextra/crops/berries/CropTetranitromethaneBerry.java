package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Tetranitromethane berry crop.
 *
 * <p>
 * Tetranitromethane is the nitration product of ethenone and nitric acid, so it is bred from the ethenone berry and
 * the nitric acid berry.
 */
public class CropTetranitromethaneBerry extends ExtraCropBaseBerry {

    public CropTetranitromethaneBerry() {
        super(
            "tetranitromethaneBerry",
            ExtraMaterialLeafVariants.tetranitromethaneBerry,
            new Color(0x494304),
            new Color(0xF2DF0D),
            8,
            VoltageIndex.HV);
    }
}
