package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.VoltageIndex;

/**
 * Dragon blood berry crop.
 *
 * <p>
 * Dragon blood is the UEV fluid brewed for the endgame, so the berry sits at the very top of the berry line. Like every
 * berry it grows on the oil soil list, takes the berry shape of the oil berry and drops two berries; the breeding tier
 * and growth time are raised to the UEV bracket, and its mutation is machine-only like the rest of the berry family.
 */
public class CropDragonBloodBerry extends ExtraCropBaseBerry {

    public CropDragonBloodBerry() {
        super(
            "dragonBloodBerry",
            ExtraMaterialLeafVariants.dragonBloodBerry,
            new Color(0x6A0010),
            new Color(0xC03040),
            2,
            VoltageIndex.UEV);
    }

    @Override
    public int getTier() {
        return 22;
    }

    @Override
    public int getGrowthDuration() {
        return 3000;
    }
}
