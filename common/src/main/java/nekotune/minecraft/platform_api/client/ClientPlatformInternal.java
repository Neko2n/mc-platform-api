package nekotune.minecraft.platform_api.client;

import java.util.ServiceLoader;
import java.util.function.Supplier;

public final class ClientPlatformInternal {

    private static volatile Supplier<IClientPlatformHelper> GET;

    private static volatile Runnable INIT;

    static {
        GET = () -> {
            INIT.run();
            return GET.get();
        };
        INIT = () -> {
            final IClientPlatformHelper implementation = ServiceLoader
                    .load(IClientPlatformHelper.class, IClientPlatformHelper.class.getClassLoader())
                    .findFirst()
                    .orElseThrow(() -> new NullPointerException("No IClientPlatformHelper implementation found"));
            GET = () -> implementation;
            INIT = () -> {
            };
        };
    }

    /**
     * Initializes the client platform service.
     */
    public static void init() {
        INIT.run();
    }

    /**
     * @return The {@link IClientPlatformHelper} singleton instance
     */
    public static IClientPlatformHelper get() {
        return GET.get();
    }

    private ClientPlatformInternal() {
    }
}
