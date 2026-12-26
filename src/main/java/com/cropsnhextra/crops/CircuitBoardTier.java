package com.cropsnhextra.crops;

import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import com.gtnewhorizon.cropsnh.api.ICropCard;

import bartworks.util.BWUtil;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.VoltageIndex;

/**
 * Maps GregTech circuit boards to their voltage tier (0 = ULV .. 14 = MAX).
 *
 * <p>
 * Tier boards are identified through their BartWorks circuit ore dictionary names.
 */
public final class CircuitBoardTier {

    public static final int MIN_TIER = VoltageIndex.ULV;
    public static final int MAX_TIER = VoltageIndex.MAX;

    private static final String[][] ORE_NAMES = { { "circuitPrimitive" }, { "circuitBasic" }, { "circuitGood" },
        { "circuitAdvanced" }, { "circuitData" }, { "circuitElite" }, { "circuitMaster" }, { "circuitUltimate" },
        { "circuitSuperconductor" }, { "circuitInfinite" }, { "circuitBio" }, { "circuitOptical", "circuitNano" },
        { "circuitExotic", "circuitPiko" }, { "circuitCosmic", "circuitQuantum" }, { "circuitTranscendent" } };

    private CircuitBoardTier() {}

    public static boolean isValidTier(int tier) {
        return tier >= MIN_TIER && tier <= MAX_TIER;
    }

    public static String[] getOreNames(int tier) {
        if (!isValidTier(tier)) {
            return new String[0];
        }
        return ORE_NAMES[tier].clone();
    }

    /**
     * Returns the voltage tier of a circuit board stack, or -1 when the stack is not a tier circuit board.
     */
    public static int getTier(ItemStack stack) {
        if (stack == null || stack.getItem() == null) {
            return -1;
        }
        int tier = BWUtil.getCircuitTierFromItemStack(stack);
        return isValidTier(tier) ? tier : -1;
    }

    public static boolean isCircuitBoard(ItemStack stack) {
        return getTier(stack) >= 0;
    }

    public static ICropCard cropForTier(int tier) {
        switch (tier) {
            case VoltageIndex.ULV:
                return ExtraCrops.CircuitBoardULV;
            case VoltageIndex.LV:
                return ExtraCrops.CircuitBoardLV;
            case VoltageIndex.MV:
                return ExtraCrops.CircuitBoardMV;
            case VoltageIndex.HV:
                return ExtraCrops.CircuitBoardHV;
            case VoltageIndex.EV:
                return ExtraCrops.CircuitBoardEV;
            case VoltageIndex.IV:
                return ExtraCrops.CircuitBoardIV;
            case VoltageIndex.LuV:
                return ExtraCrops.CircuitBoardLuV;
            case VoltageIndex.ZPM:
                return ExtraCrops.CircuitBoardZPM;
            case VoltageIndex.UV:
                return ExtraCrops.CircuitBoardUV;
            case VoltageIndex.UHV:
                return ExtraCrops.CircuitBoardUHV;
            case VoltageIndex.UEV:
                return ExtraCrops.CircuitBoardUEV;
            case VoltageIndex.UIV:
                return ExtraCrops.CircuitBoardUIV;
            case VoltageIndex.UMV:
                return ExtraCrops.CircuitBoardUMV;
            case VoltageIndex.UXV:
                return ExtraCrops.CircuitBoardUXV;
            case VoltageIndex.MAX:
                return ExtraCrops.CircuitBoardMAX;
            default:
                return null;
        }
    }

    /**
     * A representative real GregTech board for a tier.
     */
    public static ItemStack getRepresentativeBoard(int tier) {
        if (!isValidTier(tier)) {
            return null;
        }
        return getPrimaryTierBoard(tier);
    }

    private static ItemStack getPrimaryTierBoard(int tier) {
        for (String oreName : ORE_NAMES[tier]) {
            List<ItemStack> ores = OreDictionary.getOres(oreName);
            for (ItemStack stack : ores) {
                if (stack != null && stack.getItem() != null) {
                    ItemStack copy = stack.copy();
                    copy.stackSize = 1;
                    return copy;
                }
            }
        }
        switch (tier) {
            case VoltageIndex.ULV:
                return ItemList.Circuit_Primitive.get(1);
            case VoltageIndex.LV:
                return ItemList.Circuit_Basic.get(1);
            case VoltageIndex.MV:
                return ItemList.Circuit_Good.get(1);
            case VoltageIndex.HV:
                return ItemList.Circuit_Advanced.get(1);
            case VoltageIndex.EV:
                return ItemList.Circuit_Data.get(1);
            case VoltageIndex.IV:
                return ItemList.Circuit_Elite.get(1);
            case VoltageIndex.LuV:
                return ItemList.Circuit_Master.get(1);
            default:
                return null;
        }
    }
}
