package nekotune.minecraft.platform_api.client;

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

    public void subscribe(final RegisterParticleProvidersEvent.Listener listener);

    public void subscribe(final RegisterClientCommandsEvent.Listener listener);

    public void subscribe(final RegisterClientReloadListenersEvent.Listener listener);

    public static record RegisterParticleProvidersEvent(Registrar registrar) {
        public <T extends ParticleOptions> void register(final ParticleType<T> type,
                final Function<SpriteSet, ParticleProvider<T>> factory) {
            this.registrar().register(type, factory);
        }

        @FunctionalInterface
        public static interface Listener {
            public void accept(final RegisterParticleProvidersEvent event);
        }

        public static interface Registrar {
            public <T extends ParticleOptions> void register(final ParticleType<T> type,
                    final Function<SpriteSet, ParticleProvider<T>> factory);
        }
    }

    public static record RegisterClientCommandsEvent(
            CommandDispatcher<? extends SharedSuggestionProvider> dispatcher,
            CommandBuildContext context) {
        @FunctionalInterface
        public static interface Listener {
            public void accept(final RegisterClientCommandsEvent event);
        }
    }

    public static record RegisterClientReloadListenersEvent(Registrar registrar) {
        @FunctionalInterface
        public static interface Listener {
            public void accept(final RegisterClientReloadListenersEvent event);
        }

        public static interface Registrar {
            void register(final ResourceLocation id, final SimplePreparableReloadListener<?> listener);
        }
    }
}
