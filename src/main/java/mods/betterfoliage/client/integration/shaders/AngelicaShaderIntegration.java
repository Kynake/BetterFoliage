package mods.betterfoliage.client.integration.shaders;

import net.coderbot.iris.Iris;
import net.coderbot.iris.config.IrisConfig;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.client.integration.Mod;

public class AngelicaShaderIntegration extends ShaderProvider {

    public static void init() {
        if (!(instance == null && Mod.ANGELICA.isLoaded())) return;
        instance = new AngelicaShaderIntegration();
    }

    private AngelicaShaderIntegration() {}

    @Override
    protected boolean shaderEnabled() {
        IrisConfig conf = Iris.getIrisConfig();
        return conf.areShadersEnabled() && conf.getShaderPackName()
            .isPresent();
    }

    @Override
    protected void beforeApply(WindType type) {
        Block material;
        int meta;

        switch (type) {
            case Leaves -> {
                material = Blocks.leaves;
                meta = 0;
            }
            case Grass -> {
                material = Blocks.tallgrass;
                meta = 1;
            }
            case Waves -> {
                material = Blocks.waterlily;
                meta = 0;
            }
            default -> {
                BetterFoliageMod.log.warn(
                    "Trying to apply Shader Wind (Angelica) on an invalid type: {}, using default Stone material.",
                    type);
                material = Blocks.stone;
                meta = 0;
            }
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
