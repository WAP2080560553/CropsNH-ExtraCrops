package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.farming.requirements.NodeRangeGrowthRequirement;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Vis wheat. Drops two MagicBees intellect combs ({@code comb} meta 8), the Vis bee's product, and needs a Thaumcraft
 * aura node within 75 blocks to grow, the same range the Vis bee needs to work.
 */
public class CropVisWheat extends ExtraCropBaseWheat {

    public CropVisWheat() {
        super("visWheat", new Color(0x004C99), new Color(0x675ED1), VoltageIndex.LuV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 8);
        addProduct(comb);
        addProductCatalyst(comb);
        this.addGrowthRequirement(new NodeRangeGrowthRequirement(75));
    }

    @Override
    public int getTier() {
        return 11;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }
}
