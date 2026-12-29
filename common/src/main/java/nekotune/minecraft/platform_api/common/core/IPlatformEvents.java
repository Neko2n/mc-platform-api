package nekotune.minecraft.platform_api.common.core;

import java.util.function.Consumer;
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

    public void subscribe(final DatapackSyncEvent event);

    public void subscribe(final RegisterServerCommandsEvent event);

    public void subscribe(final RegisterServerReloadListenersEvent event);

    public void subscribe(final ChunkEvent.Loaded event);

    public void subscribe(final ChunkEvent.Unloaded event);

    @FunctionalInterface
    public static interface DatapackSyncEvent extends Consumer<DatapackSyncEvent.Payload> {
        public static record Payload(
                ServerPlayer player) {
        }
    }

    @FunctionalInterface
    public static interface RegisterServerCommandsEvent extends Consumer<RegisterServerCommandsEvent.Payload> {
        public static record Payload(
                CommandDispatcher<CommandSourceStack> dispatcher,
                CommandBuildContext context) {
        }
    }

    @FunctionalInterface
    public static interface RegisterServerReloadListenersEvent
            extends Consumer<RegisterServerReloadListenersEvent.Payload> {
        public static record Payload(Registrar registrar) {
            public static interface Registrar {
                void register(final ResourceLocation id,
                        final Function<HolderLookup.Provider, SimplePreparableReloadListener<?>> factory);
            }
        }
    }

    public static sealed interface ChunkEvent extends Consumer<ChunkEvent.Payload> {
        public static record Payload(LevelAccessor level, ChunkAccess chunk) {
        }

        @FunctionalInterface
        public static non-sealed interface Loaded extends ChunkEvent {}

        @FunctionalInterface
        public static non-sealed interface Unloaded extends ChunkEvent {}
    }
}
