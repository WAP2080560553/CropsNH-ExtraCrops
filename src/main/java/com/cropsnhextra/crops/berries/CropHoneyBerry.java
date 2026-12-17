package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import gregtech.api.enums.VoltageIndex;

/**
 * Honey berry.
 *
 * <p>
 * Honey is Forestry's fluid. The berry extracts into one bucket of {@code for.honey}, which the fluid extractor can
 * feed into the usual centrifuge or fermenter chains. It is an entry-tier bee product, so it sits at LV and grows on
 * farmland like the other berry crops that are not tied to the oil soil.
 */
public class CropHoneyBerry extends ExtraCropBaseBerry {

    public CropHoneyBerry() {
        super(
            "honeyBerry",
            ExtraMaterialLeafVariants.honeyBerry,
            new Color(0xC89000),
            new Color(0xFFE070),
            2,
            VoltageIndex.LV);
    }

    @Override
    public int getTier() {
        return 4;
    }

    @Override
    public int getGrowthDuration() {
        return 800;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.farmland;
    }
}
