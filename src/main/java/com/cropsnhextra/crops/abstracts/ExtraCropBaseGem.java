package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.reference.ExtraReference;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

/**
 * Shared implementation for the gem producing crops of this addon.
 *
 * <p>
 * Every gem crop behaves like CropsNH's own Olivia and Rubyne: it grows on stone, needs a block of the matching gem
 * below the stone, and harvests into a mix of dust and cut gem. Keeping the shape in one place means the individual
 * crops only declare what actually differs, which is the material, its sub-soil, the colours and the tier.
 */
public abstract class ExtraCropBaseGem extends ExtraCropCard {

    protected final Materials material;

    protected ExtraCropBaseGem(String id, Materials material, SubSoilRequirement subSoil, Color color1, Color color2) {
        this(id, material, subSoil, color1, color2, true);
    }

    /**
     * @param defaultDrops when false, the usual dust/gem drops are left out and the subclass adds its own drops.
     */
    protected ExtraCropBaseGem(String id, Materials material, SubSoilRequirement subSoil, Color color1, Color color2,
        boolean defaultDrops) {
        super(id, color1, color2);
        this.material = material;

        if (defaultDrops) {
            // CropsNH reads drop chances in ten-thousandths, so 75_00 is 75 %.
            boolean dust = ExtraCropUtils.addDrop(this, GTOreDictUnificator.get(OrePrefixes.dust, material, 1L), 75_00);
            boolean gem = ExtraCropUtils.addDrop(this, GTOreDictUnificator.get(OrePrefixes.gem, material, 1L), 25_00);
            warnIfNoDrops(id, dust || gem);
        }

        this.addSubSoilRequirement(subSoil);
        ExtraCropUtils.addMaterialCatalysts(this, material);
    }

    /**
     * Flags a crop that ended up with an empty drop table.
     *
     * <p>
     * Which item forms a GregTech material has depends on the material itself, so a gem crop whose material has neither
     * a dust nor a gem variant would harvest nothing at all. That is a silent failure otherwise, because the crop still
     * registers and still grows; this makes it visible in the log instead.
     */
    protected static void warnIfNoDrops(String id, boolean anyDropAdded) {
        if (!anyDropAdded) {
            LogHelper.warn(
                "Crop " + ExtraReference.MOD_ID
                    + ":"
                    + id
                    + " has no resolvable drop; check that its GregTech material has a dust or gem form");
        }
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
