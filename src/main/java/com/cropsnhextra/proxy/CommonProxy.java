package com.cropsnhextra.proxy;

/**
 * Server side proxy.
 *
 * <p>
 * The addon does not add any blocks, items or tile entities of its own: every crop it registers is rendered by
 * CropsNH's crop stick block, and every seed is an instance of CropsNH's generic seed item. That means there is
 * nothing to register on either side, and this proxy stays empty on purpose.
 */
public class CommonProxy {

    /** Client only hook, overridden by {@link ClientProxy}. */
    public void registerRenderers() {
        // NO-OP on the server
    }
}
