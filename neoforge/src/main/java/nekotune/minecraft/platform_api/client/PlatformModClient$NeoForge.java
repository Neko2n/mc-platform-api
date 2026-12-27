package nekotune.minecraft.platform_api.client;

import nekotune.minecraft.platform_api.common.PlatformMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = PlatformMod.MOD_ID, dist = Dist.CLIENT)
public class PlatformModClient$NeoForge {

    public PlatformModClient$NeoForge(final IEventBus eventBus, final ModContainer container) {
        PlatformModClient.init();
    }
}
