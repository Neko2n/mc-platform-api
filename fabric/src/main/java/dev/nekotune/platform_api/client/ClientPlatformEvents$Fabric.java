package dev.nekotune.platform_api.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import dev.nekotune.javautils.types.event.Event;
import dev.nekotune.javautils.types.event.IEventHook;
import dev.nekotune.javautils.types.event.ImmediateEvent;
import dev.nekotune.platform_api.client.IClientPlatformEvents.RegisterParticleProvidersEvent$Payload.Registrar;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

public class ClientPlatformEvents$Fabric implements IClientPlatformEvents {

    private static Supplier<ClientPlatformEvents$Fabric> INSTANCE = Suppliers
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

    private ClientPlatformEvents$Fabric() {
    }

    @Override
    public IEventHook<RegisterParticleProvidersEvent$Payload> onRegisterParticleProvidersEvent() {
        return REGISTER_PARTICLE_PROVIDERS;
    }
}
