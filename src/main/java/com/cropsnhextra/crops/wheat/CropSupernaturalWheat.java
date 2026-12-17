package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Supernatural wheat. Drops two MagicBees otherworldly combs ({@code comb} meta 3) and, as a specialty drop, two
 * unusual pollen ({@code pollen} meta 0) at 8%, like the Supernatural bee. Its mutation gets a second,
 * moon-phase-limited entry so breeding succeeds twice as often during the waning phase, the Supernatural bee's
 * favourite.
 */
public class CropSupernaturalWheat extends ExtraCropBaseWheat {

    public CropSupernaturalWheat() {
        super("supernaturalWheat", new Color(0xFF9D60), new Color(0xBA3B3B), VoltageIndex.EV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 3);
        addProduct(comb);
        addProductCatalyst(comb);
        ItemStack pollen = ExtraCropUtils.modItem("magicbees", "pollen", 2, 0);
        addProduct(pollen, 800);
    }

    @Override
    public int getTier() {
        return 9;
    }

    @Override
    public int getGrowthDuration() {
        return 1500;
    }
}
