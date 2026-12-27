package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import com.mojang.serialization.Codec;

import nekotune.minecraft.platform_api.common.core.Enums.Environment;
import nekotune.minecraft.platform_api.common.core.Enums.Loader;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class PlatformHelper$Fabric implements IPlatformHelper {

    private final IPlatformNetwork network = new PlatformNetwork$Fabric();

    @Override
    public boolean isModLoaded(final String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public Environment environment() {
        return switch (FabricLoader.getInstance().getEnvironmentType()) {
            case CLIENT -> Environment.CLIENT;
            case SERVER -> Environment.DEDICATED_SERVER;
        };
    }

    @Override
    public Loader loader() {
        return Loader.FABRIC;
    }

    @Override
    public <T> Registry<T> createRegistry(final String modId, final ResourceKey<Registry<T>> key) {
        return FabricRegistryBuilder.createSimple(key)
                .attribute(RegistryAttribute.SYNCED)
                .buildAndRegister();
    }

    @Override
    public <T> void createDynamicRegistry(final String modId, final ResourceKey<Registry<T>> key, final Codec<T> codec) {
        DynamicRegistries.registerSynced(key, codec);
    }

    @Override
    public <T> AbstractRegistryProvider<T> openRegistry(final String modId,
            final Supplier<Registry<T>> registry) {
        return new RegistryProvider$Fabric<>(modId, registry);
    }

    @Override
    public IPlatformEvents events() {
        return PlatformEvents$Fabric.get();
    }

    @Override
    public IPlatformNetwork network() {
        return this.network;
    }
}
