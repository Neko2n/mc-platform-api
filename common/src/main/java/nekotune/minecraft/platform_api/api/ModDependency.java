package nekotune.minecraft.platform_api.api;

import java.util.Set;

import nekotune.minecraft.platform_api.common.core.Enums;
import nekotune.minecraft.platform_api.common.core.IPlatformHelper;
import nekotune.minecraft.platform_api.common.core.PlatformInternal;

public record ModDependency(String modId, Set<Enums.Loader> loaders) {

    public boolean isLoaded() {
        final IPlatformHelper platform = PlatformInternal.get();
        return platform.isModLoaded(this.modId())
                && this.loaders().contains(platform.loader());
    }
}