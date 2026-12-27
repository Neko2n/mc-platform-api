package nekotune.minecraft.platform_api.api;

import nekotune.minecraft.platform_api.common.core.IPlatformHelper;
import nekotune.minecraft.platform_api.common.core.PlatformInternal;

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
