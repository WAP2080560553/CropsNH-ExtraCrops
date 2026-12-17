package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;

import gregtech.api.enums.Materials;

/**
 * Shared implementation for the crops that produce a non-gem material: industrial minerals and the two metals CropsNH
 * leaves unused.
 *
 * <p>
 * These materials have no gem form, so the crop yields four material leaves of its material, the same shape the gem
 * crops use. A centrifuge turns one leaf into nine dust, so a harvest works out to thirty-six dust while still needing
 * a centrifuge to reach it.
 */
public abstract class ExtraCropBaseMineral extends ExtraCropCard {

    protected final Materials material;

    protected ExtraCropBaseMineral(String id, Materials material, MaterialLeafVariant leaf,
        SubSoilRequirement subSoil, Color color1, Color color2, int breedingTier) {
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
}
