package nekotune.minecraft.platform_api.common.core;

import java.util.Objects;
import java.util.function.Supplier;

import com.mojang.serialization.Codec;

import nekotune.minecraft.platform_api.common.core.Enums.Environment;
import nekotune.minecraft.platform_api.common.core.Enums.Loader;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

public final class PlatformHelper$NeoForge implements IPlatformHelper {

    @Override
    public boolean isModLoaded(final String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }

    @Override
    public Environment environment() {
        return switch (FMLLoader.getDist()) {
            case CLIENT -> Environment.CLIENT;
            case DEDICATED_SERVER -> Environment.DEDICATED_SERVER;
        };
    }

    @Override
    public Loader loader() {
        return Loader.NEOFORGE;
    }

    @Override
    public <T> Registry<T> createRegistry(final String modId, final ResourceKey<Registry<T>> key) {
        final IEventBus modBus = getModBus(modId);
        final Registry<T> registry = new RegistryBuilder<>(key).sync(true).create();
        modBus.addListener(NewRegistryEvent.class, event -> event.register(registry));
        return registry;
    }

    @Override
    public <T> void createDynamicRegistry(final String modId, final ResourceKey<Registry<T>> key,
            final Codec<T> codec) {
        final IEventBus modBus = getModBus(modId);
        modBus.addListener(DataPackRegistryEvent.NewRegistry.class,
                event -> event.dataPackRegistry(key, codec, codec));
    }

    @Override
    public <T> AbstractRegistryProvider<T> openRegistry(final String modId,
            final Supplier<Registry<T>> registry) {
        final IEventBus modBus = getModBus(modId);
        return new RegistryProvider$NeoForge<>(modId, registry, modBus);
    }

    @Override
    public IPlatformEvents events() {
        return PlatformEvents$NeoForge.get();
    }

    @Override
    public IPlatformNetwork network() {
        return PlatformNetwork$NeoForge.get();
    }

    private static IEventBus getModBus(final String modId) {
        final ModContainer container = ModList.get().getModContainerById(modId)
                .orElseThrow(() -> new IllegalStateException("No ModContainer found for mod with ID \"" + modId + "\""));
        return Objects.requireNonNull(container.getEventBus());
    }
}
