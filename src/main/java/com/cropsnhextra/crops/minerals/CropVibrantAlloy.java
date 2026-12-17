package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;

import gregtech.api.enums.Materials;
import gregtech.api.enums.VoltageIndex;

/**
 * Vibrant alloy crop.
 *
 * <p>
 * Vibrant alloy is a GT material with dust and ingots but no ore and no metal block, so the crop has no sub-soil
 * requirement and grows on plain stone. A harvest drops four vibrant alloy leaves, each of which centrifuges into nine
 * dust. It is bred from the energetic alloy crop and the shimmerleaf, so it sits one step above energetic alloy in the
 * same chain.
 */
public class CropVibrantAlloy extends ExtraCropBaseMineral {

    public CropVibrantAlloy() {
        super(
            "vibrantAlloy",
            Materials.VibrantAlloy,
            ExtraMaterialLeafVariants.vibrantAlloyLeaf,
            null,
            new Color(0x95E011),
            new Color(0xD9F7A0),
            VoltageIndex.HV);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
