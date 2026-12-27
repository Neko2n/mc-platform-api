package nekotune.minecraft.platform_api.common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(PlatformMod.MOD_ID)
public class PlatformMod$NeoForge {

    public PlatformMod$NeoForge(final IEventBus eventBus, final ModContainer container) {
        PlatformMod.init();
    }
}
