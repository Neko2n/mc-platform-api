package nekotune.minecraft.javautils.types.event;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

import javax.annotation.OverridingMethodsMustInvokeSuper;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault 
public non-sealed class Event<T> implements IEventHook<T>, IEventSignal<T> {

    // Mods may subscribe in parallel while loading
    private final List<Consumer<T>> listeners = new CopyOnWriteArrayList<>();

    @Override
    @OverridingMethodsMustInvokeSuper 
    public void subscribe(final Consumer<T> listener) {
        this.listeners.add(listener);
    }

    @Override
    @OverridingMethodsMustInvokeSuper 
    public void post(final T payload) {
        for (final Consumer<T> listener : this.listeners) {
            listener.accept(payload);
        }
    }
}
