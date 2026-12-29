package nekotune.minecraft.platform_api.client;

import java.util.function.Consumer;
import java.util.function.Function;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;

public interface IClientPlatformEvents {

    public void subscribe(final RegisterParticleProvidersEvent event);

    public void subscribe(final RegisterClientCommandsEvent event);

    public void subscribe(final RegisterClientReloadListenersEvent event);

    @FunctionalInterface
    public static interface RegisterParticleProvidersEvent extends Consumer<RegisterParticleProvidersEvent.Payload> {
        public static record Payload(Registrar registrar) {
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

    @FunctionalInterface
    public static interface RegisterClientCommandsEvent extends Consumer<RegisterClientCommandsEvent.Payload> {
        public static record Payload(
                CommandDispatcher<? extends SharedSuggestionProvider> dispatcher,
                CommandBuildContext context) {
        }
    }

    @FunctionalInterface
    public static interface RegisterClientReloadListenersEvent
            extends Consumer<RegisterClientReloadListenersEvent.Payload> {
        public static record Payload(Registrar registrar) {
            public static interface Registrar {
                void register(final ResourceLocation id, final SimplePreparableReloadListener<?> listener);
            }
        }
    }
}
