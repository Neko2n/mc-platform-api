package nekotune.minecraft.platform_api.api;

import nekotune.minecraft.platform_api.client.ClientPlatformInternal;
import nekotune.minecraft.platform_api.client.IClientPlatformHelper;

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
