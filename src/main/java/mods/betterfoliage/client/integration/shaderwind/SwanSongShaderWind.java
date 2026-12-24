package mods.betterfoliage.client.integration.shaderwind;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

import com.ventooth.swansong.shader.ShaderEngine;
import com.ventooth.swansong.shader.ShaderEntityData;

import mods.betterfoliage.client.integration.Mod;

public class SwanSongShaderWind extends ShaderWindProvider {

    public static void init() {
        if (!(instance == null && Mod.SWANSONG.isLoaded())) return;
        instance = new SwanSongShaderWind();
    }

    private SwanSongShaderWind() {}

    @Override
    protected boolean isUsingShaders() {
        return ShaderEngine.isInitialized();
    }

    @Override
    protected void beforeApply(WindType type) {
        Block material;
        int meta;

        if (type == WindType.Waves) {
            material = Blocks.waterlily;
            meta = 0;
        } else {
            material = Blocks.tallgrass;
            meta = 1;
        }

        ShaderEntityData.get()
            .pushEntity(material, meta);
    }

    @Override
    protected void afterApplySuccess() {
        ShaderEntityData.get()
            .popEntity();
    }

    @Override
    protected void afterApplyAlways() {}
}
