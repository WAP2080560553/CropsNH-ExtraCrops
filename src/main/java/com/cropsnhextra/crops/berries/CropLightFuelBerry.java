package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Light fuel berry crop.
 *
 * <p>
 * The first of the two fuel berries, and the only two crops here that yield a liquid rather than a gas. Nothing else
 * about them changes: they are the same plant as the oil berry, they grow on the same sub-soil, and the recipe still
 * puts one berry into a fluid extraction line for one bucket of product.
 *
 * <p>
 * Light fuel is the higher-grade of the two refinery fuels, and it is the one a player is likeliest to already have a
 * large use for (combustion generators, and the chemistry that branches off it), so it gets the longer of the two
 * durations. See {@code ExtraGTRecipeLoader} for why the duration is the only knobs these recipes have.
 *
 * <p>
 * The seed colours are the golden amber the fuel is drawn in, darkened enough that the tinted seed sprite still shows
 * its shading.
 */
public class CropLightFuelBerry extends ExtraCropBaseBerry {

    public CropLightFuelBerry() {
        super(
            "lightFuelBerry",
            ExtraMaterialLeafVariants.lightFuelBerry,
            new Color(0xB98A2E),
            new Color(0xE3BC63),
            2,
            VoltageIndex.LV);
    }
}
