package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;

import gregtech.api.enums.Materials;

/**
 * Shared implementation for the gem producing crops of this addon.
 *
 * <p>
 * Every gem crop behaves like CropsNH's own Olivia and Rubyne: it grows on stone, needs a block of the matching gem
 * below the stone, and harvests into material leaves of its own material. A harvest yields four leaves; a centrifuge
 * turns one leaf into nine dust, so the crop is the start of a small processing line rather than a finished item.
 * Keeping the shape in one place means the individual crops only declare what actually differs, which is the material,
 * its leaf, its sub-soil, the colours and the tier.
 */
public abstract class ExtraCropBaseGem extends ExtraCropCard {

    protected final Materials material;

    protected ExtraCropBaseGem(String id, Materials material, MaterialLeafVariant leaf, SubSoilRequirement subSoil,
        Color color1, Color color2, int breedingTier) {
        super(id, color1, color2);
        this.material = material;
        this.setMachineBreedingTier(breedingTier);

        ExtraCropUtils.addDrop(this, leaf.get(ExtraCropUtils.LEAF_DROP_AMOUNT), 100_00);

        // A few materials (dust-only ones and alloys with no metal block) have no block a player can put
        // below the soil, so they pass null and grow on any stone instead.
        if (subSoil != null) this.addSubSoilRequirement(subSoil);
        ExtraCropUtils.addMaterialCatalysts(this, material);
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.stone;
    }

    /**
     * Diagonal cross, matching the crop these sprites are recoloured from.
     *
     * <p>
     * The render shape is not cosmetic: {@code PlantRenderer} draws the sprite on either two diagonal planes (X) or four
     * axis-aligned ones (Hash), and the base mod's gem crops are all X. The sprites in this addon are derived from
     * {@code rubyne}'s, which is an X crop, so declaring Hash here would show the art edge-on from the sides.
     */
    @Override
    public IPlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }
}
