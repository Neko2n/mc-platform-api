package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import com.mojang.serialization.Codec;

import nekotune.minecraft.platform_api.common.core.Enums.Environment;
import nekotune.minecraft.platform_api.common.core.Enums.Loader;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public interface IPlatformHelper {

    /**
     * Creates a new registry.
     * Must only be called during mod initialization.
     * 
     * @param modId The ID of the mod owning this registry
     * @param key   The registry key to create
     * @return The registry instance
     */
    public abstract <T> Registry<T> createRegistry(final String modId, final ResourceKey<Registry<T>> key);

    /**
     * Creates a new dynamic registry.
     * Must only be called during mod initialization.
     * 
     * @param modId The ID of the mod owning this registry
     * @param key   The registry key to create
     * @param codec The codec to use for serializing/deserializing objects in the
     *              registry
     */
    public abstract <T> void createDynamicRegistry(final String modId, final ResourceKey<Registry<T>> key,
            final Codec<T> codec);

    /**
     * Creates a new {@link AbstractRegistryProvider} to provide objects to a
     * registry.
     * 
     * @param modId    The ID of the mod owning this registry
     * @param registry The registry to open for writing new objects to
     * @return The registry accessor, used to register new objects to the game
     */
    public abstract <T> AbstractRegistryProvider<T> openRegistry(final String modId,
            final Supplier<Registry<T>> registry);

    /**
     * @return Network interface for sending data between the client and the server
     */
    public abstract IPlatformNetwork network();

    /**
     * @return Platform-dependent event hooks
     */
    public abstract IPlatformEvents events();

    /**
     * @return True if the mod with the given ID is loaded
     */
    public abstract boolean isModLoaded(final String modId);

    /**
     * @return True if the runtime is a developer environment
     */
    public abstract boolean isDevelopmentEnvironment();

    /**
     * @return The distribution side of the runtime environment
     */
    public abstract Environment environment();

    /**
     * @return The mod loader hosting the runtime environment
     */
    public abstract Loader loader();
}