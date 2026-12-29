package nekotune.minecraft.platform_api.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import nekotune.minecraft.platform_api.utils.types.event.Event;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(value = Dist.CLIENT)
public final class ClientPlatformEvents$NeoForge implements IClientPlatformEvents {

    private static Supplier<ClientPlatformEvents$NeoForge> INSTANCE = Suppliers
            .memoize(ClientPlatformEvents$NeoForge::new);

    public static ClientPlatformEvents$NeoForge get() {
        return INSTANCE.get();
    }

    private static final Event<RegisterParticleProvidersEvent> REGISTER_PARTICLE_PROVIDERS = new Event<>();
    private static final Event<RegisterClientCommandsEvent> REGISTER_CLIENT_COMMANDS = new Event<>();
    private static final Event<RegisterClientReloadListenersEvent> REGISTER_CLIENT_RELOAD_LISTENERS = new Event<>();

    @Override
    public void subscribe(final RegisterParticleProvidersEvent.Listener listener) {
        REGISTER_PARTICLE_PROVIDERS.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final RegisterClientCommandsEvent.Listener listener) {
        REGISTER_CLIENT_COMMANDS.subscribe(listener::accept);
    }

    @Override
    public void subscribe(final RegisterClientReloadListenersEvent.Listener listener) {
        REGISTER_CLIENT_RELOAD_LISTENERS.subscribe(listener::accept);
    }

    private ClientPlatformEvents$NeoForge() {
    }

    @SubscribeEvent
    public static void onRegisterParticleProviders(
            final net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent event) {
        REGISTER_PARTICLE_PROVIDERS.post(new RegisterParticleProvidersEvent(
                new RegisterParticleProvidersEvent.Registrar() {
                    @Override
                    public <T extends ParticleOptions> void register(final ParticleType<T> type,
                            final Function<SpriteSet, ParticleProvider<T>> factory) {
                        event.registerSpriteSet(type, factory::apply);
                    }
                }));
    }

    @SubscribeEvent
    public static void onRegisterClientCommands(
            final net.neoforged.neoforge.client.event.RegisterClientCommandsEvent event) {
        REGISTER_CLIENT_COMMANDS.post(new RegisterClientCommandsEvent(
                event.getDispatcher(), event.getBuildContext()));
    }

    @SubscribeEvent
    public static void onRegisterClientReloadListeners(
            final net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent event) {
        REGISTER_CLIENT_RELOAD_LISTENERS.post(new RegisterClientReloadListenersEvent(
                (id, listener) -> event.registerReloadListener(listener)));
    }
}
