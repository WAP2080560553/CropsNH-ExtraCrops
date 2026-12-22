package com.cropsnhextra.crops.abstracts;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.cropsnhextra.crops.ExtraCropCard;
import com.cropsnhextra.crops.ExtraSoils;
import com.cropsnhextra.farming.ExtraMaterialLeafVariant;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import com.cropsnhextra.farming.requirements.BatteryBoxGrowthRequirement;
import com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes;
import com.gtnewhorizon.cropsnh.api.ICropStickTile;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.tileentity.TileEntityCropSticks;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.VoltageIndex;

/**
 * Base class for the battery berry crops (0.0.19).
 *
 * <p>
 * Every voltage tier from LV to MAX has its own battery berry, named after the battery berry item it drops. The crops
 * grow on plain dirt/grass; a GregTech battery buffer of the same voltage tier must sit directly below the soil (two
 * blocks below the crop stick) for the crop to grow (see {@link BatteryBoxGrowthRequirement}). Their harvest yield is
 * scaled by that battery buffer: the buffer's side length (1x1..4x4) multiplies the drop count, and every voltage tier
 * above ULV adds 10% (LV x1.1, ..., MAX x2.4).
 *
 * <p>
 * The crop's own voltage tier decides which battery berry the crop drops and which battery the breeder and the seed
 * generator consume.
 */
public abstract class ExtraCropBaseBatteryBerry extends ExtraCropCard {

    /** Battery berries dropped per harvest round before the battery buffer multipliers are applied. */
    private static final int BASE_DROP_AMOUNT = 2;
    private static final int DROP_CHANCE = 100_00;
    /** Each voltage tier above ULV adds 10% to the harvest yield; MAX (index 14) reaches x2.4. */
    private static final float BONUS_PER_VOLTAGE_TIER = 0.1f;
    private static final int GROWTH_DURATION = 1200;

    /** Exact GT voltage tier colours (GTValues.TIER_COLORS), indexed by VoltageIndex (ULV..MAX). */
    private static final int[] TIER_COLORS = { 0xFF5555, 0x00AA00, 0xFFAA00, 0xFFFF55, 0x555555, 0x5555FF, 0xFF55FF,
        0x55FFFF, 0x00AA00, 0xAA0000, 0xAA00AA, 0x0000AA, 0xFF5555, 0xAA0000, 0xFFFFFF };

    /**
     * Yield multiplier for the harvest currently in progress on this thread.
     *
     * <p>
     * {@code getDropChance()} has no access to the crop stick or the world, so the multiplier is stashed by
     * {@link #onHarvest(ICropStickTile)} right before the base mod reads {@code getDropChance()} and consumed there.
     */
    private static final ThreadLocal<Float> HARVEST_YIELD_MULTIPLIER = new ThreadLocal<>();

    /** Voltage tier index (0 = ULV .. 14 = MAX) of this crop's battery hull. */
    protected final int voltageIndex;

    protected ExtraCropBaseBatteryBerry(String id, int voltageIndex) {
        super(id, new Color(TIER_COLORS[voltageIndex]), new Color(lighten(TIER_COLORS[voltageIndex])));
        this.voltageIndex = voltageIndex;
        this.setMachineBreedingTier(voltageIndex);
        this.addGrowthRequirement(new BatteryBoxGrowthRequirement(voltageIndex));
        this.addDrop(berryForTier(voltageIndex).get(BASE_DROP_AMOUNT), DROP_CHANCE);
        // The seed generator matches its catalyst stack strictly by NBT, so it consumes the empty hull/capacitor
        // instead of a battery that may carry a GT.ItemCharge tag once it has been charged.
        this.addDuplicationCatalyst(hullForTier(voltageIndex, 1));
    }

    @Override
    public int getTier() {
        return 2 * this.voltageIndex + 2;
    }

    @Override
    public int getGrowthDuration() {
        return GROWTH_DURATION;
    }

    @Override
    public ISoilList getSoilTypes() {
        return CropsNHSoilTypes.dirtGrass;
    }

    /** The GT voltage tier colour of {@code voltageIndex} (0 = ULV .. 14 = MAX) as an RGB int. */
    public static int tierColor(int voltageIndex) {
        return TIER_COLORS[voltageIndex];
    }

    @Override
    public void onHarvest(ICropStickTile te) {
        float multiplier = 1.0f;
        if (te instanceof TileEntityCropSticks) {
            TileEntityCropSticks tile = (TileEntityCropSticks) te;
            int bufferID = ExtraSoils.getBatteryBufferID(tile.getWorldObj(), tile.xCoord, tile.yCoord - 2, tile.zCoord);
            int size = ExtraSoils.getBufferSize(bufferID);
            int tier = ExtraSoils.getBufferVoltageTier(bufferID);
            if (size > 0 && tier >= 0) {
                multiplier = size * (1.0f + BONUS_PER_VOLTAGE_TIER * tier);
            }
        }
        HARVEST_YIELD_MULTIPLIER.set(multiplier);
    }

    @Override
    public float getDropChance() {
        Float multiplier = HARVEST_YIELD_MULTIPLIER.get();
        if (multiplier != null) {
            HARVEST_YIELD_MULTIPLIER.remove();
            return multiplier;
        }
        return 1.0f;
    }

    /**
     * The battery berry item of this voltage tier, which is what the crop drops on harvest.
     */
    public static ExtraMaterialLeafVariant berryForTier(int voltageIndex) {
        switch (voltageIndex) {
            case VoltageIndex.LV:
                return ExtraMaterialLeafVariants.lvBatteryBerry;
            case VoltageIndex.MV:
                return ExtraMaterialLeafVariants.mvBatteryBerry;
            case VoltageIndex.HV:
                return ExtraMaterialLeafVariants.hvBatteryBerry;
            case VoltageIndex.EV:
                return ExtraMaterialLeafVariants.evBatteryBerry;
            case VoltageIndex.IV:
                return ExtraMaterialLeafVariants.ivBatteryBerry;
            case VoltageIndex.LuV:
                return ExtraMaterialLeafVariants.luvBatteryBerry;
            case VoltageIndex.ZPM:
                return ExtraMaterialLeafVariants.zpmBatteryBerry;
            case VoltageIndex.UV:
                return ExtraMaterialLeafVariants.uvBatteryBerry;
            case VoltageIndex.UHV:
                return ExtraMaterialLeafVariants.uhvBatteryBerry;
            case VoltageIndex.UEV:
                return ExtraMaterialLeafVariants.uevBatteryBerry;
            case VoltageIndex.UIV:
                return ExtraMaterialLeafVariants.uivBatteryBerry;
            case VoltageIndex.UMV:
                return ExtraMaterialLeafVariants.umvBatteryBerry;
            case VoltageIndex.UXV:
                return ExtraMaterialLeafVariants.uxvBatteryBerry;
            case VoltageIndex.MAX:
                return ExtraMaterialLeafVariants.maxBatteryBerry;
            default:
                throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
    }

    /**
     * The empty battery hull used as the seed generator duplication catalyst for this voltage tier. LV..HV use the
     * small/medium/large battery hulls, EV..UXV the empty battery hulls, and MAX reuses the UXV hull because there is
     * no separate MAX battery hull in GregTech.
     */
    public static ItemStack hullForTier(int voltageIndex, int amount) {
        switch (voltageIndex) {
            case VoltageIndex.LV:
                return ItemList.Battery_Hull_LV.get(amount);
            case VoltageIndex.MV:
                return ItemList.Battery_Hull_MV.get(amount);
            case VoltageIndex.HV:
                return ItemList.Battery_Hull_HV.get(amount);
            case VoltageIndex.EV:
                return ItemList.BatteryHull_EV.get(amount);
            case VoltageIndex.IV:
                return ItemList.BatteryHull_IV.get(amount);
            case VoltageIndex.LuV:
                return ItemList.BatteryHull_LuV.get(amount);
            case VoltageIndex.ZPM:
                return ItemList.BatteryHull_ZPM.get(amount);
            case VoltageIndex.UV:
                return ItemList.BatteryHull_UV.get(amount);
            case VoltageIndex.UHV:
                return ItemList.BatteryHull_UHV.get(amount);
            case VoltageIndex.UEV:
                return ItemList.BatteryHull_UEV.get(amount);
            case VoltageIndex.UIV:
                return ItemList.BatteryHull_UIV.get(amount);
            case VoltageIndex.UMV:
                return ItemList.BatteryHull_UMV.get(amount);
            case VoltageIndex.UXV:
            case VoltageIndex.MAX:
                return ItemList.BatteryHull_UxV.get(amount);
            default:
                throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
    }

    /**
     * The battery consumed as the breeder catalyst for this voltage tier. LV..HV use the lithium batteries and EV..MAX
     * the full (charged) battery hulls; MAX reuses the UXV battery.
     *
     * <p>
     * The breeder catalyst requirement is registered with {@code ItemStackMap.WILDCARD_TAG}, so charged and uncharged
     * batteries both work.
     */
    public static ItemStack catalystForTier(int voltageIndex) {
        switch (voltageIndex) {
            case VoltageIndex.LV:
                return ItemList.Battery_RE_LV_Lithium.get(1);
            case VoltageIndex.MV:
                return ItemList.Battery_RE_MV_Lithium.get(1);
            case VoltageIndex.HV:
                return ItemList.Battery_RE_HV_Lithium.get(1);
            case VoltageIndex.EV:
                return ItemList.BatteryHull_EV_Full.get(1);
            case VoltageIndex.IV:
                return ItemList.BatteryHull_IV_Full.get(1);
            case VoltageIndex.LuV:
                return ItemList.BatteryHull_LuV_Full.get(1);
            case VoltageIndex.ZPM:
                return ItemList.BatteryHull_ZPM_Full.get(1);
            case VoltageIndex.UV:
                return ItemList.BatteryHull_UV_Full.get(1);
            case VoltageIndex.UHV:
                return ItemList.BatteryHull_UHV_Full.get(1);
            case VoltageIndex.UEV:
                return ItemList.BatteryHull_UEV_Full.get(1);
            case VoltageIndex.UIV:
                return ItemList.BatteryHull_UIV_Full.get(1);
            case VoltageIndex.UMV:
                return ItemList.BatteryHull_UMV_Full.get(1);
            case VoltageIndex.UXV:
            case VoltageIndex.MAX:
                return ItemList.BatteryHull_UxV_Full.get(1);
            default:
                throw new IllegalArgumentException("Unknown voltage index: " + voltageIndex);
        }
    }

    private static int lighten(int rgb) {
        int r = Math.min(255, ((rgb >> 16) & 0xFF) + 60);
        int g = Math.min(255, ((rgb >> 8) & 0xFF) + 60);
        int b = Math.min(255, (rgb & 0xFF) + 60);
        return (r << 16) | (g << 8) | b;
    }
}
