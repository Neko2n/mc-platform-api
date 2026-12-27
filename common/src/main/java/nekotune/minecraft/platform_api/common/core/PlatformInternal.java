package nekotune.minecraft.platform_api.common.core;

import java.util.ServiceLoader;
import java.util.function.Supplier;

public final class PlatformInternal {

    private static volatile Supplier<IPlatformHelper> GET;

    private static volatile Runnable INIT;

    static {
        GET = () -> {
            INIT.run();
            return GET.get();
        };
        INIT = () -> {
            final IPlatformHelper implementation = ServiceLoader
                    .load(IPlatformHelper.class, IPlatformHelper.class.getClassLoader())
                    .findFirst()
                    .orElseThrow(() -> new NullPointerException("No IPlatformHelper implementation found"));
            GET = () -> implementation;
            INIT = () -> {
            };
        };
    }

    /**
     * Initializes the platform service.
     */
    public static void init() {
        INIT.run();
    }

    /**
     * @return The {@link IPlatformHelper} singleton instance
     */
    public static IPlatformHelper get() {
        return GET.get();
    }

    private PlatformInternal() {
    }
}
