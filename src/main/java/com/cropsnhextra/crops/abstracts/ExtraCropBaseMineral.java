package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

/**
 * Shared implementation for the crops that produce a non-gem material: industrial minerals and the two metals CropsNH
 * leaves unused.
 *
 * <p>
 * These materials have no gem form, so the crop yields a single guaranteed drop of nine dust, the same amount a stone
 * lily produces. Nine is the amount that compresses into one block, which keeps the crops relevant for players who want
 * to build storage blocks rather than feed a centrifuge.
 */
public abstract class ExtraCropBaseMineral extends ExtraCropCard {

    protected final Materials material;

    protected ExtraCropBaseMineral(String id, Materials material, SubSoilRequirement subSoil, Color color1,
        Color color2) {
        super(id, color1, color2);
        this.material = material;

        ExtraCropUtils.addDrop(this, GTOreDictUnificator.get(OrePrefixes.dust, material, 9L), 100_00);
        this.addSubSoilRequirement(subSoil);
        ExtraCropUtils.addMaterialCatalysts(this, material);
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.stone;
    }
}
