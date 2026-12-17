package com.cropsnhextra.crops.bee;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBee;
import com.cropsnhextra.utility.ExtraCropUtils;
import gregtech.api.enums.VoltageIndex;

/**
 * Thaumic shards crop.
 *
 * <p>
 * Drops the seven Thaumcraft shards in equal shares. A harvest gives two shards on average, matching the other
 * non-GregTech item crops; which primal shard comes out is random.
 */
public class CropThaumicShards extends ExtraCropBaseBee {

    public CropThaumicShards() {
        super("thaumicShards", new Color(0x6B4FA0), new Color(0xB090E0), VoltageIndex.MV);
        for (int meta = 0; meta < 7; meta++) {
            ItemStack shard = ExtraCropUtils.modItem("Thaumcraft", "ItemShard", 1, meta);
            addProduct(shard, 28_57);
            addProductCatalyst(shard);
        }
    }

    @Override
    public int getTier() {
        return 6;
    }

    @Override
    public int getGrowthDuration() {
        return 1200;
    }
}
