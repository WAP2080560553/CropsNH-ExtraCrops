package com.cropsnhextra.crops.minerals;

import java.awt.Color;
import com.cropsnhextra.crops.ExtraSubSoils;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Cosmic neutronium crop. Grows on a cosmic neutronium block and drops four cosmic neutronium leaves. Bred from the neutronium crop and the star wart, the UV cosmic metal.
 */
public class CropCosmicNeutronium extends ExtraCropBaseMineral {

    public CropCosmicNeutronium() {
        super(
            "cosmicNeutronium",
            Materials.CosmicNeutronium,
            ExtraMaterialLeafVariants.cosmicNeutroniumLeaf,
            ExtraSubSoils.cosmicNeutronium,
            new Color(0x323237),
            new Color(0x98989B),
            VoltageIndex.UV);
    }

    @Override
    public int getTier() {
        return 18;
    }

    @Override
    public int getGrowthDuration() {
        return 2600;
    }
}
