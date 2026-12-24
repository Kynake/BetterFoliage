package mods.betterfoliage.client.integration.shaders;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

import com.ventooth.swansong.shader.ShaderEngine;
import com.ventooth.swansong.shader.ShaderEntityData;

import mods.betterfoliage.client.integration.Mod;

public class SwanSongShaderIntegration extends ShaderProvider {

    public static void init() {
        if (!(instance == null && Mod.SWANSONG.isLoaded())) return;
        instance = new SwanSongShaderIntegration();
    }

    private SwanSongShaderIntegration() {}

    @Override
    protected boolean shaderEnabled() {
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
