package nekotune.minecraft.platform_api.common;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nekotune.minecraft.platform_api.common.core.PlatformInternal;

public final class PlatformMod {
    public static final String MOD_ID = "platform_api";
    public static final String MOD_NAME = "Platform API";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    private static final CompletableFuture<Void> MOD_LOADED = new CompletableFuture<>();

    public static CompletionStage<Void> onModLoaded() {
        return MOD_LOADED.minimalCompletionStage();
    }

    public static void init() {
        PlatformInternal.init();
        MOD_LOADED.complete(null);
    }

    private PlatformMod() {
    }
}
