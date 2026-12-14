package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.VoltageIndex;

/**
 * Nitric acid berry crop.
 *
 * <p>
 * Nitric acid is the one chemical berry whose breeding recipe needs HV: the base breeder tier cannot hold the three
 * gas parents, so the crop card raises the machine breeding recipe tier to HV.
 */
public class CropNitricAcidBerry extends ExtraCropBaseBerry {

    public CropNitricAcidBerry() {
        super(
            "nitricAcidBerry",
            ExtraMaterialLeafVariants.nitricAcidBerry,
            new Color(0x34410B),
            new Color(0x78981B),
            8);
    }

    @Override
    public int getMachineBreedingRecipeTier() {
        return VoltageIndex.HV;
    }
}
