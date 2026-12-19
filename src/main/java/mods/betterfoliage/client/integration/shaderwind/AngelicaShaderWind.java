package mods.betterfoliage.client.integration.shaderwind;

import net.coderbot.iris.Iris;
import net.minecraft.init.Blocks;

import mods.betterfoliage.client.integration.Mod;

public class AngelicaShaderWind extends ShaderWindProvider {

    public static void init() {
        if (!(instance == null && Mod.ANGELICA.isLoaded())) return;
        instance = new AngelicaShaderWind();
    }

    private AngelicaShaderWind() {}

    @Override
    protected void beforeApply() {
        Iris.setShaderMaterialOverride(Blocks.tallgrass, 1);
    }

    @Override
    protected void afterApplySuccess() {}

    @Override
    protected void afterApplyAlways() {
        Iris.resetShaderMaterialOverride();
    }
}
