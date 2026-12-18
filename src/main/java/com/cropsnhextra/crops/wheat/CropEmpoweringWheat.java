package com.cropsnhextra.crops.wheat;

import java.awt.Color;

import net.minecraft.tileentity.TileEntity;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseWheat;
import com.cropsnhextra.utility.ThaumcraftCompat;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import gregtech.api.enums.VoltageIndex;

/**
 * Empowering wheat, the charged wheat the request asked for.
 *
 * <p>
 * It behaves like the Empowering bee: while it grows it randomly adds aspects to aura nodes within 8 blocks, capped at
 * 256 per aspect. Besides two vanilla wheat it has no other product.
 */
public class CropEmpoweringWheat extends ExtraCropBaseWheat {

    private static final int GROW_RANGE = 8;

    public CropEmpoweringWheat() {
        super("empoweringWheat", new Color(0x96FFBC), new Color(0x675ED1), VoltageIndex.LuV);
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
    public String getFlavourText() {
        return "cropsnhextra_crops.empoweringWheat.flavour";
    }

    @Override
    public void onGrowthTick(ICropStickTile te) {
        if (!(te instanceof TileEntity)) return;
        TileEntity tile = (TileEntity) te;
        ThaumcraftCompat.growNodeInRange(tile.getWorldObj(), tile.xCoord, tile.yCoord, tile.zCoord, GROW_RANGE);
    }
}
