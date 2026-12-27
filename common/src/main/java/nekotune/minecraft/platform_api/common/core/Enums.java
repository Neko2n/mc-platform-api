package nekotune.minecraft.platform_api.common.core;

public final class Enums {

    public static enum Loader {
        NEOFORGE,
        FABRIC;
    }

    public static enum Environment {
        CLIENT,
        DEDICATED_SERVER;
    }

    private Enums() {
    }
}
