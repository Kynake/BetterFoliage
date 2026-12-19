package mods.betterfoliage.client.integration.shaderwind;

import net.minecraft.init.Blocks;

import com.ventooth.swansong.shader.ShaderEntityData;

import mods.betterfoliage.client.integration.Mod;

public class SwanSongShaderWind extends ShaderWindProvider {

    public static void init() {
        if (!(instance == null && Mod.SWANSONG.isLoaded())) return;
        instance = new SwanSongShaderWind();
    }

    private SwanSongShaderWind() {}

    @Override
    protected void beforeApply() {
        ShaderEntityData.get()
            .pushEntity(Blocks.tallgrass, 1);
    }

    @Override
    protected void afterApplySuccess() {
        ShaderEntityData.get()
            .popEntity();
    }

    @Override
    protected void afterApplyAlways() {}
}
