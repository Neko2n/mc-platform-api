package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class RegistryProvider$Fabric<T> extends AbstractRegistryProvider<T> {

    public RegistryProvider$Fabric(final String modId, final Supplier<Registry<T>> registry) {
        super(modId, registry);
    }

    @Override
    protected <I extends T> Supplier<I> register(final ResourceLocation id, final Supplier<I> supplier) {
        final I value = supplier.get();
        Registry.registerForHolder(this.registry.get(), id, value);
        return () -> value;
    }
}
