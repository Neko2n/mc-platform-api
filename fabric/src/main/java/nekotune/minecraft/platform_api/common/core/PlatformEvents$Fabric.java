package nekotune.minecraft.platform_api.common.core;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

import javax.annotation.ParametersAreNonnullByDefault;

import com.google.common.base.Suppliers;
import com.mojang.brigadier.CommandDispatcher;

import nekotune.minecraft.platform_api.utils.types.event.Event;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SyncDataPackContents;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.chunk.LevelChunk;

public final class PlatformEvents$Fabric implements IPlatformEvents {

    private static final Supplier<PlatformEvents$Fabric> INSTANCE = Suppliers.memoize(PlatformEvents$Fabric::new);

    public static PlatformEvents$Fabric get() {
        return INSTANCE.get();
    }

    public static final Event<DatapackSyncEvent> DATAPACK_SYNC = new Event<>();
    public static final Event<RegisterServerCommandsEvent> REGISTER_SERVER_COMMANDS = new Event<>();
    public static final Event<ChunkEvent.Loaded> CHUNK_LOAD = new Event<>();
    public static final Event<ChunkEvent.Unloaded> CHUNK_UNLOAD = new Event<>();
    
    public static final RegisterServerReloadListenersEvent REGISTER_SERVER_RELOAD_LISTENERS = new RegisterServerReloadListenersEvent(
            (id, factory) -> ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(id,
                    registries -> wrapReloadListener(id, factory.apply(registries))));

    public PlatformEvents$Fabric() {
        ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register(new SyncDataPackContents() {
            @Override
            public void onSyncDataPackContents(final ServerPlayer player, final boolean joined) {
                DATAPACK_SYNC.post(new DatapackSyncEvent(player));
            }
        });
        CommandRegistrationCallback.EVENT.register(new CommandRegistrationCallback() {
            @Override
            public void register(final CommandDispatcher<CommandSourceStack> dispatcher,
                    final CommandBuildContext registryAccess, final CommandSelection environment) {
                REGISTER_SERVER_COMMANDS.post(new RegisterServerCommandsEvent(dispatcher, registryAccess));
            }
        });
        ServerChunkEvents.CHUNK_LOAD.register(new ServerChunkEvents.Load() {
            @Override
            public void onChunkLoad(final ServerLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_LOAD.post(new ChunkEvent.Loaded(world, chunk));
            }
        });
        ServerChunkEvents.CHUNK_UNLOAD.register(new ServerChunkEvents.Unload() {
            @Override
            public void onChunkUnload(final ServerLevel world, final LevelChunk chunk) {
                PlatformEvents$Fabric.CHUNK_UNLOAD.post(new ChunkEvent.Unloaded(world, chunk));
            }
        });
    }

    @Override
    public void subscribe(final DatapackSyncEvent.Listener listener) {
        DATAPACK_SYNC.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final RegisterServerCommandsEvent.Listener listener) {
        REGISTER_SERVER_COMMANDS.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final RegisterServerReloadListenersEvent.Listener listener) {
        listener.accept(REGISTER_SERVER_RELOAD_LISTENERS);
    }

    @Override
    public void subscribe(final ChunkEvent.Loaded.Listener listener) {
        CHUNK_LOAD.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final ChunkEvent.Unloaded.Listener listener) {
        CHUNK_UNLOAD.subscribe(listener::accept);
    }

    public static IdentifiableResourceReloadListener wrapReloadListener(
            final ResourceLocation id,
            final SimplePreparableReloadListener<?> listener) {
        return new IdentifiableResourceReloadListener() {

            @Override
            @ParametersAreNonnullByDefault
            public CompletableFuture<Void> reload(final PreparationBarrier preparationBarrier,
                    final ResourceManager resourceManager,
                    final ProfilerFiller preparationsProfiler,
                    final ProfilerFiller reloadProfiler, final Executor backgroundExecutor,
                    final Executor gameExecutor) {
                return listener.reload(preparationBarrier, resourceManager, preparationsProfiler,
                        reloadProfiler, backgroundExecutor, gameExecutor);
            }

            @Override
            public ResourceLocation getFabricId() {
                return id;
            }
        };
    }
}
