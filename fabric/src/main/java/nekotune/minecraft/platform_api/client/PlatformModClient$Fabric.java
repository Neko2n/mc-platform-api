package nekotune.minecraft.platform_api.client;

import java.util.function.Consumer;

import nekotune.minecraft.platform_api.common.core.PlatformNetwork$Fabric;
import nekotune.minecraft.platform_api.common.core.PlatformNetwork$Fabric.NetworkRegistryEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class PlatformModClient$Fabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        PlatformModClient.init();
        PlatformNetwork$Fabric.onClientPayloadHandlerRegistered
                .subscribe(PlatformModClient$Fabric::registerPayload);
    }

    private static <T extends CustomPacketPayload> void registerPayload(final NetworkRegistryEvent.PayloadHandler<T> callback) {
        final Consumer<T> handler = callback.handler();
        ClientPlayNetworking.registerGlobalReceiver(callback.payload(),
                (payload, context) -> handler.accept(payload));
    }
}
