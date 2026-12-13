package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.cropsnhextra.crops.ExtraCropCard;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;

import gregtech.api.enums.VoltageIndex;

/**
 * Shared implementation for the berry crops that yield a GregTech gas.
 *
 * <p>
 * CropsNH's own {@code CropOilBerry} is the model: a tier 8 crop that only grows on the oil soil list, matures in 1200
 * ticks, drops two of its berry at full chance, and is obtainable through the crop breeder rather than through ordinary
 * crossbreeding. Copying those numbers instead of inventing new ones keeps the three gases in the same cost bracket as
 * the oil berry they descend from, so a player who has already built the breeder does not have to build a second,
 * harder chain for them.
 *
 * <p>
 * The one thing this class cannot copy is the drop itself. {@code CropOilBerry} hard codes
 * {@code CropsNHItemList.oilBerry}, a field the base mod fills in during its own {@code preInit}; the gas berries are
 * new meta values on the same item, so they are passed in by the subclass instead.
 */
public abstract class ExtraCropBaseBerry extends ExtraCropCard {

    /** How many berries a harvest yields. Matches {@code CropOilBerry}. */
    private static final int DROP_AMOUNT = 2;

    /** Drop chance in ten-thousandths; 100_00 is guaranteed. */
    private static final int DROP_CHANCE = 100_00;

    protected ExtraCropBaseBerry(String id, MaterialLeafVariant berry, Color color1, Color color2) {
        super(id, color1, color2);

        this.addDrop(berry.get(DROP_AMOUNT), DROP_CHANCE);

        // Oil berries only spawn in hot, barren places, because that is where the base mod's oil crops live. The gases
        // are children of that line, so they inherit the same biome preference rather than getting one of their own.
        this.addLikedBiomes(BiomeDictionary.Type.HOT, BiomeDictionary.Type.WASTELAND);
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
    public int getMachineBreedingRecipeTier() {
        return VoltageIndex.MV;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.oil;
    }
}
