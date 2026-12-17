package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.cropsnhextra.crops.ExtraCropCard;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;

import gregtech.api.enums.VoltageIndex;

/**
 * Shared implementation for the berry crops that yield a GregTech gas or refinery fuel.
 *
 * <p>
 * CropsNH's own {@code CropOilBerry} is the model: a tier 8 crop that only grows on the oil soil list, matures in 1200
 * ticks, drops two of its berry at full chance, and is obtainable through the crop breeder rather than through ordinary
 * crossbreeding. Copying those numbers instead of inventing new ones keeps the gases in the same cost bracket as the oil
 * berry they descend from, so a player who has already built the breeder does not have to build a second, harder chain
 * for them.
 *
 * <p>
 * The one thing this class cannot copy is the drop itself. {@code CropOilBerry} hard codes
 * {@code CropsNHItemList.oilBerry}, a field the base mod fills in during its own {@code preInit}; the gas berries are
 * new meta values on the same item, so they are passed in by the subclass instead.
 *
 * <p>
 * Unlike the oil berry, none of these crops declares a liked biome. The oil berry restricts itself to hot, barren biomes
 * because that is where the base mod's oil line lives; the gas berries are meant to be growable wherever a player has
 * built the oil soil they need, so the biome preference is deliberately left empty.
 */
public abstract class ExtraCropBaseBerry extends ExtraCropCard {

    /** How many berries a harvest yields. Matches {@code CropOilBerry} unless the crop asks for more. */
    private static final int DEFAULT_DROP_AMOUNT = 2;

    /** Drop chance in ten-thousandths; 100_00 is guaranteed. */
    private static final int DROP_CHANCE = 100_00;

    protected ExtraCropBaseBerry(String id, MaterialLeafVariant berry, Color color1, Color color2) {
        this(id, berry, color1, color2, DEFAULT_DROP_AMOUNT);
    }

    protected ExtraCropBaseBerry(String id, MaterialLeafVariant berry, Color color1, Color color2, int dropAmount) {
        this(id, berry, color1, color2, dropAmount, VoltageIndex.MV);
    }

    /**
     * @param breedingTier voltage tier of the crop breeder recipe, matching the tier the product is normally made at.
     */
    protected ExtraCropBaseBerry(
        String id,
        MaterialLeafVariant berry,
        Color color1,
        Color color2,
        int dropAmount,
        int breedingTier) {
        super(id, color1, color2);
        this.setMachineBreedingTier(breedingTier);

        this.addDrop(berry.get(dropAmount), DROP_CHANCE);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.oil;
    }
}
