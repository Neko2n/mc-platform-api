package dev.nekotune.platform_api.api;

import dev.nekotune.platform_api.common.core.IPlatformHelper;
import dev.nekotune.platform_api.common.core.PlatformInternal;

public final class Platform {

    /**
     * @return The active loader-specific implementation of {@link IPlatformHelper}.
     * @apiNote Shorthand for {@link PlatformInternal#get}
     */
    public static IPlatformHelper get() {
        return PlatformInternal.get();
    }

    private Platform() {
    }
}
