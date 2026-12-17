package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Arcane wheat. Drops two MagicBees occult combs ({@code comb} meta 2) and, as a specialty drop, two enchanting drops
 * ({@code drop} meta 0) at 9%, like the Arcane bee. Its mutation gets a second, moon-phase-limited entry so breeding
 * succeeds twice as often during the waxing gibbous phase, the Arcane bee's favourite.
 */
public class CropArcaneWheat extends ExtraCropBaseWheat {

    public CropArcaneWheat() {
        super("arcaneWheat", new Color(0xD242DF), new Color(0xFF9D60), VoltageIndex.EV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 2);
        addProduct(comb);
        addProductCatalyst(comb);
        ItemStack drop = ExtraCropUtils.modItem("magicbees", "drop", 2, 0);
        addProduct(drop, 900);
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
