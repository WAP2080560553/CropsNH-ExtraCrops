package com.cropsnhextra.reference;

/**
 * Static metadata for the addon.
 *
 * <p>
 * {@link #VERSION} has to be kept in sync with {@code modVersion} in {@code gradle.properties}: Gradle substitutes the
 * property into {@code mcmod.info} and the jar name, while the {@code @Mod} annotation needs a compile time constant, so
 * the two cannot share a single source of truth without code generation. The build is what keeps them honest, because
 * the jar name and the version reported to Forge both come from Gradle; a stale constant here would only show up in the
 * mod list, which is why the two are bumped together in the same commit.
 */
public final class ExtraReference {

    /** Registry id of this mod. Everything this addon registers lives under this namespace. */
    public static final String MOD_ID = "cropsnhextra";

    /** Human readable name, shown in the mod list. */
    public static final String MOD_NAME = "CropsNH Extra Crops";

    /** Chinese name, used by the documentation and the GitHub repository. */
    public static final String MOD_NAME_CN = "CropsNH额外作物";

    /** Mod version, mirrored from {@code modVersion} in {@code gradle.properties}. */
    public static final String VERSION = "0.0.1-GTNH";

    /** Base package, used to build the proxy class names below. */
    public static final String MOD_GROUP = "com.cropsnhextra";

    public static final String CLIENT_PROXY_CLASS = MOD_GROUP + ".proxy.ClientProxy";
    public static final String SERVER_PROXY_CLASS = MOD_GROUP + ".proxy.CommonProxy";

    /** The mod this addon plugs into. */
    public static final String CROPSNH_MOD_ID = "cropsnh";

    private ExtraReference() {}
}
