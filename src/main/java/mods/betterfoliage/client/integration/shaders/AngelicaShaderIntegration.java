package mods.betterfoliage.client.integration.shaders;

import net.coderbot.iris.Iris;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

import mods.betterfoliage.client.integration.Mod;

public class AngelicaShaderIntegration extends ShaderProvider {

    public static void init() {
        if (!(instance == null && Mod.ANGELICA.isLoaded())) return;
        instance = new AngelicaShaderIntegration();
    }

    private AngelicaShaderIntegration() {}

    @Override
    protected boolean shaderEnabled() {
        return Iris.getIrisConfig()
            .areShadersEnabled();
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

        Iris.setShaderMaterialOverride(material, meta);
    }

    @Override
    protected void afterApplySuccess() {}

    @Override
    protected void afterApplyAlways() {
        Iris.resetShaderMaterialOverride();
    }
}
