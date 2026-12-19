package mods.betterfoliage.client.integration.shaderwind;

import mods.betterfoliage.client.integration.Mod;
import mods.betterfoliage.config.Configs;

public abstract class ShaderWindProvider {

    protected static ShaderWindProvider instance = null;

    protected abstract void beforeApply();

    protected abstract void afterApplySuccess();

    protected abstract void afterApplyAlways();

    public static boolean isAnyShaderModLoaded() {
        return Mod.ANGELICA.isLoaded() || Mod.SWANSONG.isLoaded();
    }

    public static boolean applyShaderWind() {
        if (!Configs.ModCompat.shaderWind) return false;
        if (instance != null) {
            instance.beforeApply();
        }
        return true;
    }

    public static void resetShaderWind(boolean wasApplied) {
        if (instance == null) return;
        if (wasApplied) {
            instance.afterApplySuccess();
        }
        instance.afterApplyAlways();
    }
}
