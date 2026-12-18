package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ThaumcraftCompat;
import gregtech.api.enums.VoltageIndex;

/**
 * Attuned wheat, the entry crop of the Thaumcraft wheat line.
 *
 * <p>
 * Besides two vanilla wheat it drops random mana beans, copying the base mod's mana bean crop: one bean of each primal
 * aspect (air, fire, water, earth, order, entropy) with a 16.66% chance each.
 */
public class CropAttunedWheat extends ExtraCropBaseWheat {

    public CropAttunedWheat() {
        super("attunedWheat", new Color(0x0086A8), new Color(0x8D75A0), VoltageIndex.HV);
        for (String aspect : ThaumcraftCompat.PRIMAL_ASPECTS) {
            addProduct(ThaumcraftCompat.createManaBean(aspect, 1), 16_66);
        }
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 1400;
    }
}
