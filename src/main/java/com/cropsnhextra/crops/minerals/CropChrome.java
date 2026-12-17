package com.cropsnhextra.crops.minerals;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseMineral;
import com.gtnewhorizon.cropsnh.api.CropsNHSubSoilTypes;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Chrome crop.
 *
 * <p>
 * Chrome reuses {@code CropsNHSubSoilTypes.chrome}. That requirement ships with the base mod and is filled in by its
 * {@code SubSoilRequirementLoader}, but no base mod crop actually uses it, so it is the one sub-soil this addon can take
 * over without inventing a new one.
 *
 * <p>
 * Chrome is a stainless steel ingredient, which puts it well into the mid game: tier 7 with a long growth time, so a
 * chrome farm complements mining rather than replacing it.
 */
public class CropChrome extends ExtraCropBaseMineral {

    public CropChrome() {
        super(
            "chrome",
            Materials.Chrome,
            ExtraMaterialLeafVariants.chromeLeaf,
            CropsNHSubSoilTypes.chrome,
            new Color(0xB8D8E8),
            new Color(0xE0F4FF),
            VoltageIndex.MV);
        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HILLS);
    }

    @Override
    public int getTier() {
        return 7;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
