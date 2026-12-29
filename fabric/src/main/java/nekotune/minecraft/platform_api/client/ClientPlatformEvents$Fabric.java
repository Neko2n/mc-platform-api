package nekotune.minecraft.platform_api.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;
import com.mojang.brigadier.CommandDispatcher;

import nekotune.minecraft.platform_api.common.core.IPlatformEvents.ChunkEvent;
import nekotune.minecraft.platform_api.common.core.PlatformEvents$Fabric;
import nekotune.minecraft.platform_api.utils.types.event.Event;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.chunk.LevelChunk;

public class ClientPlatformEvents$Fabric implements IClientPlatformEvents {

    private static final Supplier<ClientPlatformEvents$Fabric> INSTANCE = Suppliers
            .memoize(ClientPlatformEvents$Fabric::new);

    public static ClientPlatformEvents$Fabric get() {
        return INSTANCE.get();
    }
    
    public static final Event<RegisterClientCommandsEvent> REGISTER_CLIENT_COMMANDS = new Event<>();

    private static final RegisterParticleProvidersEvent REGISTER_PARTICLE_PROVIDERS = new RegisterParticleProvidersEvent(
            new RegisterParticleProvidersEvent.Registrar() {
                @Override
                public <T extends ParticleOptions> void register(final ParticleType<T> type,
                        final Function<SpriteSet, ParticleProvider<T>> factory) {
                    ParticleFactoryRegistry.getInstance().register(type, factory::apply);
                }
            });

    private static final RegisterClientReloadListenersEvent REGISTER_CLIENT_RELOAD_LISTENERS = new RegisterClientReloadListenersEvent(
            (id, listener) -> ResourceManagerHelper.get(PackType.CLIENT_RESOURCES)
                    .registerReloadListener(PlatformEvents$Fabric.wrapReloadListener(id, listener)));

    public ClientPlatformEvents$Fabric() {

        ClientChunkEvents.CHUNK_LOAD.register(new ClientChunkEvents.Load() {
            @Override
            public void onChunkLoad(final ClientLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_LOAD.post(new ChunkEvent.Loaded(world, chunk));
            }
        });
        ClientChunkEvents.CHUNK_UNLOAD.register(new ClientChunkEvents.Unload() {
            @Override
            public void onChunkUnload(final ClientLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_UNLOAD.post(new ChunkEvent.Unloaded(world, chunk));
            }
        });
        ClientCommandRegistrationCallback.EVENT.register(new ClientCommandRegistrationCallback() {
            @Override
            public void register(final CommandDispatcher<FabricClientCommandSource> dispatcher,
                    final CommandBuildContext registryAccess) {
                REGISTER_CLIENT_COMMANDS.post(new RegisterClientCommandsEvent(dispatcher, registryAccess));
            }
        });
    }

    @Override
    public void subscribe(final RegisterParticleProvidersEvent.Listener listener) {
        listener.accept(REGISTER_PARTICLE_PROVIDERS);
    }

    @Override
    public void subscribe(final RegisterClientCommandsEvent.Listener listener) {
        REGISTER_CLIENT_COMMANDS.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final RegisterClientReloadListenersEvent.Listener listener) {
        listener.accept(REGISTER_CLIENT_RELOAD_LISTENERS);
    }
}
