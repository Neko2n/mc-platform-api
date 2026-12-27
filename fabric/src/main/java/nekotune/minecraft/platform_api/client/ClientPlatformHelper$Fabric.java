package nekotune.minecraft.platform_api.client;

public final class ClientPlatformHelper$Fabric implements IClientPlatformHelper {

    @Override
    public IClientPlatformEvents events() {
        return ClientPlatformEvents$Fabric.get();
    }
}
