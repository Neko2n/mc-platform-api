package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import nekotune.minecraft.platform_api.utils.types.event.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public final class PlatformEvents$NeoForge implements IPlatformEvents {

    private static final Supplier<PlatformEvents$NeoForge> INSTANCE = Suppliers.memoize(PlatformEvents$NeoForge::new);

    public static PlatformEvents$NeoForge get() {
        return INSTANCE.get();
    }

    private static final Event<DatapackSyncEvent> DATAPACK_SYNC = new Event<>();
    private static final Event<RegisterServerCommandsEvent> REGISTER_SERVER_COMMANDS = new Event<>();
    private static final Event<RegisterServerReloadListenersEvent> REGISTER_SERVER_RELOAD_LISTENERS = new Event<>();
    private static final Event<ChunkEvent.Loaded> CHUNK_LOAD = new Event<>();
    private static final Event<ChunkEvent.Unloaded> CHUNK_UNLOAD = new Event<>();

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
        REGISTER_SERVER_RELOAD_LISTENERS.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final ChunkEvent.Loaded.Listener listener) {
        CHUNK_LOAD.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final ChunkEvent.Unloaded.Listener listener) {
        CHUNK_UNLOAD.subscribe(listener::accept);
    }

    private PlatformEvents$NeoForge() {
    }

    @SubscribeEvent
    public static void onDatapackSyncEvent(final OnDatapackSyncEvent event) {
        event.getRelevantPlayers().forEach(player -> {
            DATAPACK_SYNC.post(new DatapackSyncEvent(player));
        });
    }

    @SubscribeEvent
    public static void onRegisterCommandsEvent(final RegisterCommandsEvent event) {
        REGISTER_SERVER_COMMANDS.post(new RegisterServerCommandsEvent(
                event.getDispatcher(), event.getBuildContext()));
    }

    @SubscribeEvent
    public static void onAddReloadListener(final AddReloadListenerEvent event) {
        REGISTER_SERVER_RELOAD_LISTENERS.post(new RegisterServerReloadListenersEvent(
                (id, factory) -> event.addListener(factory.apply(event.getRegistryAccess()))));
    }

    @SubscribeEvent
    public static void onChunkLoad(final net.neoforged.neoforge.event.level.ChunkEvent.Load event) {
        CHUNK_LOAD.post(new ChunkEvent.Loaded(event.getLevel(), event.getChunk()));
    }

    @SubscribeEvent
    public static void onChunkUnload(final net.neoforged.neoforge.event.level.ChunkEvent.Unload event) {
        CHUNK_UNLOAD.post(new ChunkEvent.Unloaded(event.getLevel(), event.getChunk()));
    }
}
