package com.cropsnhextra.crops.gems;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraSubSoils;
import com.cropsnhextra.crops.abstracts.ExtraCropBaseGem;

import gregtech.api.enums.Materials;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Amethyst crop.
 *
 * <p>
 * Amethyst is a Nether and Twilight Forest gem in GregTech, so the crop is placed at tier 4 with a long growth time:
 * a player who wants the gem without dimension travel has to invest in a seed bed and in the mutation chain that leads
 * here, which is the tradeoff the base mod already uses for its own dimension gated gems.
 */
public class CropAmethyst extends ExtraCropBaseGem {

    public CropAmethyst() {
        super(
            "amethyst",
            Materials.Amethyst,
            ExtraMaterialLeafVariants.amethystLeaf,
            ExtraSubSoils.amethyst,
            new Color(0x8F4FBF),
            new Color(0xC9A0E8),
            VoltageIndex.LV);
        this.addLikedBiomes(BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.MAGICAL);
    }

    @Override
    public int getTier() {
        return 4;
    }

    @Override
    public int getGrowthDuration() {
        return 1600;
    }
}
