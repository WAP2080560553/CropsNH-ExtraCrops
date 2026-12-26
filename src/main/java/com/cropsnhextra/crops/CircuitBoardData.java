package com.cropsnhextra.crops;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import com.gtnewhorizon.cropsnh.api.IAdditionalCropData;

/**
 * Remembers which circuit board item was planted on a circuit board crop.
 *
 * <p>
 * CropsNH's seed data only stores the crop id and seed stats, so the exact board stack is kept in the crop's extra
 * data. It is written to the tile entity's NBT and synced to clients with the crop stick description packet.
 */
public class CircuitBoardData implements IAdditionalCropData {

    private static final String NBT_BOARD = "board";
    private static final String NBT_HARVESTED = "harvested";

    private final ItemStack board;
    private boolean harvested;

    public CircuitBoardData(ItemStack board) {
        if (board != null && board.getItem() != null) {
            this.board = board.copy();
            this.board.stackSize = 1;
        } else {
            this.board = null;
        }
    }

    public CircuitBoardData(NBTTagCompound nbt) {
        ItemStack loaded = null;
        if (nbt != null && nbt.hasKey(NBT_BOARD, 10)) {
            loaded = ItemStack.loadItemStackFromNBT(nbt.getCompoundTag(NBT_BOARD));
        }
        if (loaded != null && loaded.getItem() != null) {
            this.board = loaded;
            this.board.stackSize = 1;
        } else {
            this.board = null;
        }
        this.harvested = nbt != null && nbt.getBoolean(NBT_HARVESTED);
    }

    public ItemStack getBoard() {
        return board == null ? null : board.copy();
    }

    public boolean isHarvested() {
        return harvested;
    }

    public void setHarvested(boolean harvested) {
        this.harvested = harvested;
    }

    @Override
    public NBTTagCompound writeToNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        if (board != null) {
            NBTTagCompound boardTag = new NBTTagCompound();
            board.writeToNBT(boardTag);
            nbt.setTag(NBT_BOARD, boardTag);
        }
        nbt.setBoolean(NBT_HARVESTED, harvested);
        return nbt;
    }
}
