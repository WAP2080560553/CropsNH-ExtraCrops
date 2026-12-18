package com.cropsnhextra.crops.berries;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBatteryBerry;

import gregtech.api.enums.VoltageIndex;

/**
 * UHV battery berry.
 *
 * <p>
 * Drops the Small Neutronium Battery and can only be planted on a GregTech battery buffer. Harvest yield is scaled by the battery
 * buffer it grows on: the buffer's grid size (x1 for 1x1 .. x4 for 4x4) times 1.0 + 0.1 * the buffer's voltage tier
 * (ULV x1.0 .. MAX x2.4).
 */
public class CropUHVBatteryBerry extends ExtraCropBaseBatteryBerry {

    public CropUHVBatteryBerry() {
        super("uhvBatteryBerry", VoltageIndex.UHV);
    }
}
