package nekotune.minecraft.platform_api.common.core;

import java.util.LinkedList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.annotation.ParametersAreNonnullByDefault;

import nekotune.minecraft.platform_api.utils.types.event.Event;
import nekotune.minecraft.platform_api.utils.types.event.IEventHook;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public final class PlatformNetwork$Fabric implements IPlatformNetwork {

    private static final NetworkRegistryEvent clientPayloadHandlerRegistered = new NetworkRegistryEvent();
    public static final IEventHook<NetworkRegistryEvent.PayloadHandler<?>> onClientPayloadHandlerRegistered = clientPayloadHandlerRegistered;

    @Override
    public void sendToClient(final ServerPlayer player, final CustomPacketPayload payload) {
        ServerPlayNetworking.send(player, payload);
    }

    @Override
    public void sendToServer(final CustomPacketPayload payload) {
        ClientPlayNetworking.send(payload);
    }

    @Override
    public void sendToClientsTrackingEntity(final Entity entity, final CustomPacketPayload payload) {
        for (final ServerPlayer player : PlayerLookup.tracking(entity)) {
            ServerPlayNetworking.send(player, payload);
        }
    }

    @Override
    public <T extends CustomPacketPayload> void register$S2C(final Type<T> type,
            final StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {
        PayloadTypeRegistry.playS2C().register(type, codec);
    }

    @Override
    public <T extends CustomPacketPayload> void handle$S2C(final Type<T> type,
            final Consumer<T> handler) {
        clientPayloadHandlerRegistered.post(new NetworkRegistryEvent.PayloadHandler<>(type, handler));
    }

    @Override
    public <T extends CustomPacketPayload> void register$C2S(final Type<T> type,
            final StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {
        PayloadTypeRegistry.playC2S().register(type, codec);
    }

    @Override
    public <T extends CustomPacketPayload> void handle$C2S(final Type<T> type,
            final BiConsumer<T, ServerPlayer> handler) {
        ServerPlayNetworking.registerGlobalReceiver(type,
                (payload, context) -> handler.accept(payload, context.player()));
    }

    /**
     * Implementation of {@link Event} which stores and provides posts for future
     * subscribers.
     */
    @ParametersAreNonnullByDefault
    public static final class NetworkRegistryEvent extends Event<NetworkRegistryEvent.PayloadHandler<?>> {

        private final LinkedList<PayloadHandler<?>> posts = new LinkedList<>();

        @Override
        public synchronized void subscribe(final Consumer<PayloadHandler<?>> listener) {
            super.subscribe(listener);
            for (final PayloadHandler<?> post : this.posts)
                listener.accept(post);
        }

        @Override
        public synchronized void post(final PayloadHandler<?> payload) {
            super.post(payload);
            this.posts.add(payload);
        }

        public static record PayloadHandler<T extends CustomPacketPayload>(Type<T> payload, Consumer<T> handler) {
        }
    }
}
