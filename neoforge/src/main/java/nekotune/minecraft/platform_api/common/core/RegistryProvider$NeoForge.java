package nekotune.minecraft.platform_api.common.core;

import java.util.function.Supplier;

import com.google.common.base.Suppliers;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RegistryProvider$NeoForge<T> extends AbstractRegistryProvider<T> {

    private final Supplier<DeferredRegister<T>> deferredRegister;

    public RegistryProvider$NeoForge(final String modId, final Supplier<Registry<T>> registry,
            final IEventBus eventBus) {
        super(modId, registry);
        this.deferredRegister = Suppliers.memoize(() -> {
            final DeferredRegister<T> d = DeferredRegister.create(this.registry.get(), this.modId);
            d.register(eventBus);
            return d;
        });
    }

    @Override
    protected <I extends T> Supplier<I> register(final ResourceLocation id, final Supplier<I> supplier) {
        return this.deferredRegister.get().register(id.getPath(), supplier);
    }
}
