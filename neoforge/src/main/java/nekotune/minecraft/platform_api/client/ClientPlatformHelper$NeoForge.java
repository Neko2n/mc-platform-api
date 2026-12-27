package nekotune.minecraft.platform_api.client;

public final class ClientPlatformHelper$NeoForge implements IClientPlatformHelper {

    @Override
    public IClientPlatformEvents events() {
        return ClientPlatformEvents$NeoForge.get();
    }
}
