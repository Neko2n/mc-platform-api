package nekotune.minecraft.platform_api.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import nekotune.minecraft.javautils.types.event.Event;
import nekotune.minecraft.javautils.types.event.IEventHook;
import nekotune.minecraft.javautils.types.event.ImmediateEvent;
import nekotune.minecraft.platform_api.client.IClientPlatformEvents.RegisterParticleProvidersEvent$Payload.Registrar;
import nekotune.minecraft.platform_api.common.core.IPlatformEvents.ChunkEvent$Payload;
import nekotune.minecraft.platform_api.common.core.PlatformEvents$Fabric;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.world.level.chunk.LevelChunk;

public class ClientPlatformEvents$Fabric implements IClientPlatformEvents {

    private static final Supplier<ClientPlatformEvents$Fabric> INSTANCE = Suppliers
            .memoize(ClientPlatformEvents$Fabric::new);

    public static ClientPlatformEvents$Fabric get() {
        return INSTANCE.get();
    }

    private static final Event<RegisterParticleProvidersEvent$Payload> REGISTER_PARTICLE_PROVIDERS = new ImmediateEvent<>(
            new RegisterParticleProvidersEvent$Payload(new Registrar() {
                @Override
                public <T extends ParticleOptions> void register(final ParticleType<T> type,
                        final Function<SpriteSet, ParticleProvider<T>> factory) {
                    ParticleFactoryRegistry.getInstance().register(type, factory::apply);
                }
            }));

    public ClientPlatformEvents$Fabric() {

        ClientChunkEvents.CHUNK_LOAD.register(new ClientChunkEvents.Load() {
            @Override
            public void onChunkLoad(final ClientLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_LOAD.post(new ChunkEvent$Payload(world, chunk));
            }
        });
        ClientChunkEvents.CHUNK_UNLOAD.register(new ClientChunkEvents.Unload() {
            @Override
            public void onChunkUnload(final ClientLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_UNLOAD.post(new ChunkEvent$Payload(world, chunk));
            }
        });
    }

    @Override
    public IEventHook<RegisterParticleProvidersEvent$Payload> onRegisterParticleProvidersEvent() {
        return REGISTER_PARTICLE_PROVIDERS;
    }
}
