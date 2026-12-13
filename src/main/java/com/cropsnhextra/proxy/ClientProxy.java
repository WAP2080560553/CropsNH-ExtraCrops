package com.cropsnhextra.proxy;

/**
 * Client side proxy.
 *
 * <p>
 * Crop sprites are not registered here: CropsNH walks its own {@code CropRegistry} while stitching the crop stick
 * texture atlas, so a crop that is registered during {@code postInit} already gets its sprites bound without the addon
 * having to hook the texture stitch event.
 */
public class ClientProxy extends CommonProxy {
}
