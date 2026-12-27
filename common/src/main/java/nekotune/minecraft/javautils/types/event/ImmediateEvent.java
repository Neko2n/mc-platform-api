package nekotune.minecraft.javautils.types.event;

import java.util.function.Consumer;

import javax.annotation.ParametersAreNonnullByDefault;

/**
 * An event which is always ready, so each listener is called with the payload
 * as soon as it subscribes.
 */
@ParametersAreNonnullByDefault
public final class ImmediateEvent<T> extends Event<T> {

    private final T payload;

    public ImmediateEvent(final T payload) {
        this.payload = payload;
    }

    @Override
    public void subscribe(final Consumer<T> listener) {
        super.subscribe(listener);
        listener.accept(this.payload);
    }
}
