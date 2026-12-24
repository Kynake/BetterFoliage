package mods.betterfoliage.client.integration.shaderwind;

import mods.betterfoliage.client.integration.Mod;
import mods.betterfoliage.config.Configs;

public abstract class ShaderWindProvider {

    protected static ShaderWindProvider instance = null;

    protected abstract boolean isUsingShaders();

    protected abstract void beforeApply(WindType type);

    protected abstract void afterApplySuccess();

    protected abstract void afterApplyAlways();

    public static boolean isAnyShaderModLoaded() {
        return Mod.ANGELICA.isLoaded() || Mod.SWANSONG.isLoaded();
    }

    public static boolean applyShaderWind(WindType type) {
        if (instance == null || !Configs.ModCompat.shaderWind || !instance.isUsingShaders()) return false;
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
        Wind,
        Waves,
    }
}
