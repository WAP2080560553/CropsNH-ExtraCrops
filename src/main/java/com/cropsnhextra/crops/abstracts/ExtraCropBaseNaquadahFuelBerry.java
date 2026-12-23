package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import com.gtnewhorizon.cropsnh.farming.materialleaf.MaterialLeafVariant;

/**
 * Shared implementation for the naquadah fuel berry crops (Mk-I .. Mk-VI).
 *
 * <p>
 * These follow the refinery fuel berries: oil soil, 1200 tick growth, two berries per harvest. The difference is the
 * tier. Each berry yields one of GoodGenerator's naquadah-based fuels, so the crop tier follows the voltage that
 * fuel's own recipe runs at, using the same {@code 2 * voltageIndex + 2} mapping as the battery berries and the
 * dragon blood berry.
 */
public abstract class ExtraCropBaseNaquadahFuelBerry extends ExtraCropBaseBerry {

    protected final int voltageIndex;

    protected ExtraCropBaseNaquadahFuelBerry(String id, MaterialLeafVariant berry, Color color1, Color color2,
        int dropAmount, int voltageIndex) {
        super(id, berry, color1, color2, dropAmount, voltageIndex);
        this.voltageIndex = voltageIndex;
    }

    @Override
    public int getTier() {
        return 2 * this.voltageIndex + 2;
    }
}
