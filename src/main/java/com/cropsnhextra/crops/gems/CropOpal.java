package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;

/**
 * Opal crop.
 *
 * <p>
 * Opal is only obtainable from GregTech's small ores, so the crop sits one tier above the other gems: it is meant as a
 * late-game supply line, not as an early shortcut.
 */
public class CropOpal extends ExtraCropBaseGem {

    public CropOpal() {
        super("opal", Materials.Opal, ExtraSubSoils.opal, new Color(0xA8C8D8), new Color(0xE8F4FF));

        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.COLD);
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
