package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import nekotune.minecraft.javautils.types.event.Event;
import nekotune.minecraft.javautils.types.event.IEventHook;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;

@EventBusSubscriber
public final class PlatformEvents$NeoForge implements IPlatformEvents {

    private static final Supplier<PlatformEvents$NeoForge> INSTANCE = Suppliers.memoize(PlatformEvents$NeoForge::new);

    public static PlatformEvents$NeoForge get() {
        return INSTANCE.get();
    }

    private static final Event<DatapackSyncEvent$Payload> DATAPACK_SYNC = new Event<>();
    private static final Event<RegisterCommandsEvent$Payload> REGISTER_COMMANDS = new Event<>();
    private static final Event<RegisterReloadListenersEvent$Payload> REGISTER_RELOAD_LISTENERS = new Event<>();
    private static final Event<ChunkEvent$Payload> CHUNK_LOAD = new Event<>();
    private static final Event<ChunkEvent$Payload> CHUNK_UNLOAD = new Event<>();

    private PlatformEvents$NeoForge() {
    }

    @Override
    public IEventHook<DatapackSyncEvent$Payload> onDatapackSyncEvent() {
        return DATAPACK_SYNC;
    }

    @Override
    public IEventHook<RegisterCommandsEvent$Payload> onRegisterCommandsEvent() {
        return REGISTER_COMMANDS;
    }

    @Override
    public IEventHook<RegisterReloadListenersEvent$Payload> onRegisterReloadListenersEvent() {
        return REGISTER_RELOAD_LISTENERS;
    }

    @Override
    public IEventHook<ChunkEvent$Payload> onChunkLoadEvent() {
        return CHUNK_LOAD;
    }

    @Override
    public IEventHook<ChunkEvent$Payload> onChunkUnloadEvent() {
        return CHUNK_UNLOAD;
    }

    @SubscribeEvent
    public static void onDatapackSyncEvent(final OnDatapackSyncEvent event) {
        event.getRelevantPlayers().forEach(player -> {
            DATAPACK_SYNC.post(new DatapackSyncEvent$Payload(player));
        });
    }

    @SubscribeEvent
    public static void onRegisterCommandsEvent(final RegisterCommandsEvent event) {
        REGISTER_COMMANDS.post(new RegisterCommandsEvent$Payload(event.getDispatcher(), event.getBuildContext()));
    }

    @SubscribeEvent
    public static void onAddReloadListener(final AddReloadListenerEvent event) {
        REGISTER_RELOAD_LISTENERS.post(new RegisterReloadListenersEvent$Payload(
                (id, factory) -> event.addListener(factory.apply(event.getRegistryAccess()))));
    }

    @SubscribeEvent
    public static void onChunkLoad(final ChunkEvent.Load event) {
        CHUNK_LOAD.post(new ChunkEvent$Payload(event.getLevel(), event.getChunk()));
    }

    @SubscribeEvent
    public static void onChunkUnload(final ChunkEvent.Unload event) {
        CHUNK_UNLOAD.post(new ChunkEvent$Payload(event.getLevel(), event.getChunk()));
    }
}
