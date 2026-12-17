package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ExtraCropUtils;
import com.cropsnhextra.utility.ThaumcraftCompat;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import gregtech.api.enums.VoltageIndex;

/**
 * Empowering wheat, the charged wheat the request asked for.
 *
 * <p>
 * It behaves like the Empowering bee: while it grows it randomly adds aspects to aura nodes within 8 blocks, capped at
 * 256 per aspect, and it drops two MagicBees intellect combs ({@code comb} meta 8) plus, as a specialty drop, two
 * Forestry crystalline pollen ({@code pollen} meta 1) at 2%.
 */
public class CropEmpoweringWheat extends ExtraCropBaseWheat {

    private static final int GROW_RANGE = 8;

    public CropEmpoweringWheat() {
        super("empoweringWheat", new Color(0x96FFBC), new Color(0x675ED1), VoltageIndex.LuV);
        ItemStack comb = ExtraCropUtils.modItem("magicbees", "comb", 2, 8);
        addProduct(comb);
        addProductCatalyst(comb);
        ItemStack pollen = ExtraCropUtils.modItem("Forestry", "pollen", 2, 1);
        addProduct(pollen, 200);
    }

    @Override
    public int getTier() {
        return 12;
    }

    @Override
    public int getGrowthDuration() {
        return 2000;
    }

    @Override
    public void onGrowthTick(ICropStickTile te) {
        if (!(te instanceof TileEntity)) return;
        TileEntity tile = (TileEntity) te;
        ThaumcraftCompat.growNodeInRange(tile.getWorldObj(), tile.xCoord, tile.yCoord, tile.zCoord, GROW_RANGE);
    }
}
