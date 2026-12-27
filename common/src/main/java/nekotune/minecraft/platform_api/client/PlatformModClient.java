package nekotune.minecraft.platform_api.client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public final class PlatformModClient {

    private static final CompletableFuture<Void> MOD_LOADED = new CompletableFuture<>();

    public static CompletionStage<Void> onModLoaded() {
        return MOD_LOADED.minimalCompletionStage();
    }

    public static void init() {
        ClientPlatformInternal.init();
        MOD_LOADED.complete(null);
    }

    private PlatformModClient() {
    }
}
