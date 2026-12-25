package mods.betterfoliage.client.integration.shaders;

import mods.betterfoliage.client.integration.Mod;
import mods.betterfoliage.config.Configs;

/// Provides a general method of interfacing with useful features that shader mods may provide
public abstract class ShaderProvider {

    protected static ShaderProvider instance = null;

    protected abstract boolean shaderEnabled();

    protected abstract void beforeApply(WindType type);

    protected abstract void afterApplySuccess();

    protected abstract void afterApplyAlways();

    public static boolean isAnyShaderModLoaded() {
        return Mod.ANGELICA.isLoaded() || Mod.SWANSONG.isLoaded();
    }

    public static boolean isUsingShaders() {
        return instance != null && instance.shaderEnabled();
    }

    public static boolean applyShaderWind(WindType type) {
        if (instance == null || !Configs.ModCompat.shaderWind || !instance.shaderEnabled()) return false;
        instance.beforeApply(type);
        return true;
    }

    public static void resetShaderWind(boolean wasApplied) {
        if (instance == null) return;
        if (wasApplied) {
            instance.afterApplySuccess();
        }
        instance.afterApplyAlways();
    }

    public enum WindType {
        Leaves,
        Grass,
        Waves,
    }
}
