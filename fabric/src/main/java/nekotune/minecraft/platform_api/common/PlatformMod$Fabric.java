package nekotune.minecraft.platform_api.common;

import net.fabricmc.api.ModInitializer;

public class PlatformMod$Fabric implements ModInitializer {

    @Override
    public void onInitialize() {
        PlatformMod.init();
    }
}
