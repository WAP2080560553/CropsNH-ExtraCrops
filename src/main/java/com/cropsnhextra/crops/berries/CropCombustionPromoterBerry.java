package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Combustion promoter berry crop.
 *
 * <p>
 * Combustion promoter is the generator additive GregTech New Horizons brews in the large chemical reactor from a
 * nitrate, liquid oxygen and nitrogen dioxide. The two existing gas berries stand in for the oxygen and nitrogen feeds,
 * while the nitrate stays a breeding catalyst, the same way the acetic acid berry takes a dust of carbon on top of its
 * two gas parents.
 */
public class CropCombustionPromoterBerry extends ExtraCropBaseBerry {

    public CropCombustionPromoterBerry() {
        super(
            "combustionPromoterBerry",
            ExtraMaterialLeafVariants.combustionPromoterBerry,
            new Color(0x0DA057),
            new Color(0x68F3AD),
            8,
            VoltageIndex.MV);
    }
}
