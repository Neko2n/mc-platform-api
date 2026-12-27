package nekotune.minecraft.platform_api.client;

import java.util.function.Function;

import nekotune.minecraft.javautils.types.event.IEventHook;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

public interface IClientPlatformEvents {

    public IEventHook<RegisterParticleProvidersEvent$Payload> onRegisterParticleProvidersEvent();

    public static record RegisterParticleProvidersEvent$Payload(Registrar registrar) {
        public <T extends ParticleOptions> void register(final ParticleType<T> type,
                final Function<SpriteSet, ParticleProvider<T>> factory) {
            this.registrar().register(type, factory);
        }

        public static interface Registrar {
            public <T extends ParticleOptions> void register(final ParticleType<T> type,
                    final Function<SpriteSet, ParticleProvider<T>> factory);
        }
    }
}
