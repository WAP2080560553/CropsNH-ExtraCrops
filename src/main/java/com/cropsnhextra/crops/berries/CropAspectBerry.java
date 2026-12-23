package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariant;
import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISeedShape;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.api.SeedShape;

import gregtech.api.enums.VoltageIndex;

/**
 * A Thaumcraft aspect berry, registered only when Thaumcraft is installed.
 *
 * <p>
 * The crop is built from the runtime aspect registry instead of a fixed class per aspect, so aspects added by
 * Thaumcraft addons get a crop too. The sprite set is the glowshroom mushroom recoloured to the aspect's colour, with
 * five growth stages like the base mod's glowshroom; the seed keeps the spore shape so the generic seed icon is tinted
 * with the aspect colours.
 */
public class CropAspectBerry extends ExtraCropBaseBerry {

    private final String aspectTag;
    private final String[] componentTags;
    private final String texturePath;

    public CropAspectBerry(String id, ExtraMaterialLeafVariant berry, String aspectTag, String[] componentTags,
        int color, String texturePath) {
        super(id, berry, new Color(color), new Color(lighten(color)), 2, VoltageIndex.MV);
        this.aspectTag = aspectTag;
        this.componentTags = componentTags == null ? new String[0] : componentTags.clone();
        this.texturePath = texturePath;
    }

    public String getAspectTag() {
        return this.aspectTag;
    }

    /** The aspect tags this aspect is made of, empty for a primal aspect. */
    public String[] getComponentTags() {
        return this.componentTags.clone();
    }

    @Override
    public ISeedShape getSeedShape() {
        return SeedShape.spore;
    }

    @Override
    public IPlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }

    @Override
    public int getMaxGrowthStage() {
        return 5;
    }

    @Override
    protected String getBaseTexturePath() {
        return this.texturePath;
    }

    private static int lighten(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;
        r += (255 - r) * 45 / 100;
        g += (255 - g) * 45 / 100;
        b += (255 - b) * 45 / 100;
        return (r << 16) | (g << 8) | b;
    }
}
