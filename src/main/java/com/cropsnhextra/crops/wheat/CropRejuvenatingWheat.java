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
 * Rejuvenating wheat. Besides two vanilla wheat it drops eight MagicBees intellect drops ({@code drop} meta 1) and,
 * while it grows, slowly charges aura nodes within 16 blocks back towards their base aspect amounts, the way the
 * Rejuvenating bee does. Its mutation additionally has to happen within 25 blocks of a node.
 */
public class CropRejuvenatingWheat extends ExtraCropBaseWheat {

    private static final int RECHARGE_RANGE = 16;

    public CropRejuvenatingWheat() {
        super("rejuvenatingWheat", new Color(0x91D0D9), new Color(0x675ED1), VoltageIndex.LuV);
        ItemStack drop = ExtraCropUtils.modItem("MagicBees", "drop", 8, 1);
        addProduct(drop);
    }

    @Override
    public int getTier() {
        return 11;
    }

    @Override
    public int getGrowthDuration() {
        return 1800;
    }

    @Override
    public String getFlavourText() {
        return "cropsnhextra_crops.rejuvenatingWheat.flavour";
    }

    @Override
    public void onGrowthTick(ICropStickTile te) {
        if (!(te instanceof TileEntity)) return;
        TileEntity tile = (TileEntity) te;
        ThaumcraftCompat.rechargeNodeInRange(tile.getWorldObj(), tile.xCoord, tile.yCoord, tile.zCoord, RECHARGE_RANGE);
    }
}
