package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Diesel berry crop.
 *
 * <p>
 * Diesel is the refined middle cut of the oil chain, sitting between the two refinery fuels this addon already grows.
 * It is bred from the light fuel berry and the heavy fuel berry rather than from the oil berry directly, so the two
 * fuel berries become the parents of the next grade.
 */
public class CropDieselBerry extends ExtraCropBaseBerry {

    public CropDieselBerry() {
        super(
            "dieselBerry",
            ExtraMaterialLeafVariants.dieselBerry,
            new Color(0x6B592E),
            new Color(0xC9B482),
            8,
            VoltageIndex.MV);
    }
}
