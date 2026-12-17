package com.cropsnhextra.crops.berries;

import java.awt.Color;

import com.cropsnhextra.crops.abstracts.ExtraCropBaseBerry;
import com.cropsnhextra.farming.ExtraMaterialLeafVariants;
import gregtech.api.enums.VoltageIndex;

/**
 * Argon berry crop.
 *
 * <p>
 * Argon is the inert gas the pack uses for its arc furnace and plasma lines. Getting it means separating air, which is
 * a mid-tier chemical job, so the berry is a convenience rather than a shortcut, and it stays in the oil berry's tier.
 *
 * <p>
 * GregTech draws argon as pure green (0x00FF00). A saturated green tint on a 16x16 seed reads as a bright sticker, so
 * the seed colours pull the saturation down while keeping the hue.
 */
public class CropArgonBerry extends ExtraCropBaseBerry {

    public CropArgonBerry() {
        super(
            "argonBerry",
            ExtraMaterialLeafVariants.argonBerry,
            new Color(0x3F9E52),
            new Color(0x74C98A),
            2,
            VoltageIndex.IV);
    }
}
