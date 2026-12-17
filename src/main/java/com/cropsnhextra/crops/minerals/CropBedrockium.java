package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Bedrockium crop.
 *
 * <p>
 * Grows on a bedrockium ore block and drops four bedrockium leaves. The proposal's parents were firestone and
 * corpseplant, but that pair is already the dark steel recipe from 0.0.13 and a parent pair can only name one output,
 * so bedrockium takes firestone and enderbloom instead: the volcanic metal and the End flower, EV.
 */
public class CropBedrockium extends ExtraCropBaseMineral {

    public CropBedrockium() {
        super(
            "bedrockium",
            Materials.Bedrockium,
            ExtraMaterialLeafVariants.bedrockiumLeaf,
            ExtraSubSoils.bedrockium,
            new Color(0x2B2B2B),
            new Color(0x6E6E6E),
            VoltageIndex.EV);
    }

    @Override
    public int getTier() {
        return 10;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }
}
