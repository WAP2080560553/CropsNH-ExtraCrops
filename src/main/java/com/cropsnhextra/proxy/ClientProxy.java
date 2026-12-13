package com.cropsnhextra.proxy;

import net.minecraft.util.IIcon;
import net.minecraftforge.client.event.TextureStitchEvent;

import com.cropsnhextra.crops.ExtraCropLoader;
import com.cropsnhextra.reference.ExtraReference;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.utility.LogHelper;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

/**
 * Client side proxy.
 *
 * <p>
 * Crop sprites are not registered here: CropsNH walks its own {@code CropRegistry} while stitching the crop stick
 * texture atlas, so a crop that is registered during {@code postInit} already gets its sprites bound without the addon
 * having to hook the texture stitch event.
 *
 * <p>
 * The one thing this proxy does do is verify that, after the stitch, every crop of this addon really holds a sprite.
 * A crop whose texture is missing from the jar still registers without error and only shows up as a missing texture in
 * world, so without this check a packaging mistake would be invisible until someone planted the crop. The check is
 * logged at warn level so it survives a normal release log.
 */
@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy {

    private static final String PREFIX = ExtraReference.MOD_ID + ":";

    @Override
    public void registerRenderers() {
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(this);
    }

    /**
     * Runs once per texture atlas rebuild.
     *
     * <p>
     * Only the blocks atlas matters: crop sprites are registered through {@code BlockCropSticks.registerBlockIcons},
     * which is part of the block atlas. The guard on {@code event.map.getTextureType() == 0} keeps the item atlas pass
     * from reporting every crop as broken.
     */
    @SubscribeEvent
    public void onTextureStitch(TextureStitchEvent.Post event) {
        if (event.map.getTextureType() != 0) return;
        // The client reloads its resource packs before CropsNH's postInit runs, so the first stitch sees an empty
        // registry. Checking before then would report a packaging error on every single launch.
        if (!ExtraCropLoader.isRegistered()) return;

        int checked = 0;
        StringBuilder broken = new StringBuilder();
        for (ICropCard crop : CropRegistry.instance.getAllInRegistrationOrder()) {
            if (!crop.getId().startsWith(PREFIX)) continue;
            checked++;
            IIcon[] sprites = crop.getSprites();
            if (sprites == null || sprites.length == 0) {
                broken.append(broken.length() == 0 ? "" : ", ").append(crop.getId());
                continue;
            }
            for (IIcon sprite : sprites) {
                // A sprite that was never bound resolves to the missing texture, which is what a wrong file name or a
                // texture that was left out of the jar looks like at runtime.
                if (sprite == null || "missingno".equals(sprite.getIconName())) {
                    broken.append(broken.length() == 0 ? "" : ", ").append(crop.getId());
                    break;
                }
            }
        }

        if (checked == 0) {
            LogHelper.warn(ExtraReference.MOD_NAME + ": no crops found in the registry during texture stitch");
        } else if (broken.length() > 0) {
            LogHelper.warn(
                ExtraReference.MOD_NAME + ": " + broken + " have no bound sprite, check the texture files in the jar");
        } else {
            LogHelper.info(ExtraReference.MOD_NAME + ": all " + checked + " crops have their sprites bound");
        }
    }
}
