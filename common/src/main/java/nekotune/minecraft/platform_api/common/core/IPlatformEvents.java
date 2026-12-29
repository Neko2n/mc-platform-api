package nekotune.minecraft.platform_api.common.core;

import java.util.function.Function;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.chunk.ChunkAccess;

public interface IPlatformEvents {

    public void subscribe(final DatapackSyncEvent.Listener listener);

    public void subscribe(final RegisterServerCommandsEvent.Listener listener);

    public void subscribe(final RegisterServerReloadListenersEvent.Listener listener);

    public void subscribe(final ChunkEvent.Loaded.Listener listener);

    public void subscribe(final ChunkEvent.Unloaded.Listener listener);

    public static record DatapackSyncEvent(ServerPlayer player) {
        @FunctionalInterface
        public static interface Listener {
            public void accept(final DatapackSyncEvent event);
        }
    }

    public static record RegisterServerCommandsEvent(
            CommandDispatcher<CommandSourceStack> dispatcher,
            CommandBuildContext context) {
        @FunctionalInterface
        public static interface Listener {
            public void accept(final RegisterServerCommandsEvent event);
        }
    }

    public static record RegisterServerReloadListenersEvent(Registrar registrar) {
        @FunctionalInterface
        public static interface Listener {
            public void accept(final RegisterServerReloadListenersEvent event);
        }

        public static interface Registrar {
            void register(final ResourceLocation id,
                    final Function<HolderLookup.Provider, SimplePreparableReloadListener<?>> factory);
        }
    }

    public static sealed interface ChunkEvent {
        public LevelAccessor level();

        public ChunkAccess chunk();

        public static record Loaded(LevelAccessor level, ChunkAccess chunk) implements ChunkEvent {
            @FunctionalInterface
            public static interface Listener {
                public void accept(final ChunkEvent.Loaded event);
            }
        }

        public static record Unloaded(LevelAccessor level, ChunkAccess chunk) implements ChunkEvent {
            @FunctionalInterface
            public static interface Listener {
                public void accept(final ChunkEvent.Unloaded event);
            }
        }
    }
}
