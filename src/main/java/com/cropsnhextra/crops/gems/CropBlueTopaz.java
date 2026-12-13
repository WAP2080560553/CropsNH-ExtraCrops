package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;

/**
 * Blue topaz crop.
 *
 * <p>
 * Blue topaz is the irradiated variant of topaz, so the crop is placed one tier above its parent and grows in cold
 * biomes, mirroring the way the base mod treats its own tiered gem crops.
 */
public class CropBlueTopaz extends ExtraCropBaseGem {

    public CropBlueTopaz() {
        super("blueTopaz", Materials.BlueTopaz, ExtraSubSoils.blueTopaz, new Color(0x3A6FD8), new Color(0x9CC4FF));

        this.addLikedBiomes(BiomeDictionary.Type.COLD, BiomeDictionary.Type.MOUNTAIN);
    }

    @Override
    public int getTier() {
        return 9;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
