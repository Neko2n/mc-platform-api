package nekotune.minecraft.platform_api.client;

public interface IClientPlatformHelper {
    
    /**
     * @return Platform-dependent event hooks
     */
    public abstract IClientPlatformEvents events();
}