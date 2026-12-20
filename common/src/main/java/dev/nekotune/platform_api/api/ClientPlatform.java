package dev.nekotune.platform_api.api;

import dev.nekotune.platform_api.client.ClientPlatformInternal;
import dev.nekotune.platform_api.client.IClientPlatformHelper;

public final class ClientPlatform {

    /**
     * @return The active loader-specific implementation of {@link IClientPlatformHelper}.
     * @apiNote Shorthand for {@link ClientPlatformInternal#get}
     */
    public static IClientPlatformHelper get() {
        return ClientPlatformInternal.get();
    }

    private ClientPlatform() {
    }
}
