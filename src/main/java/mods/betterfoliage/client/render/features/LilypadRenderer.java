package mods.betterfoliage.client.render.features;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.Tags;
import mods.betterfoliage.client.integration.GT5UIntegration;
import mods.betterfoliage.client.integration.GT6Integration;
import mods.betterfoliage.client.integration.ManaMetalIntegration;
import mods.betterfoliage.client.integration.shaders.ShaderProvider;
import mods.betterfoliage.client.render.BlockRenderer;
import mods.betterfoliage.client.render.ISpriteProvider;
import mods.betterfoliage.client.render.RenderUtils;
import mods.betterfoliage.client.resource.SpriteSet;
import mods.betterfoliage.config.Configs;
import mods.betterfoliage.mixins.interfaces.minecraft.IRendererByType;
import mods.betterfoliage.utils.MathUtils;

public class LilypadRenderer extends BlockRenderer {

    private static final float LILYPAD_HEIGHT = 0.015625f;

    // Distance to place the roots away from the lilypad main body when using shaders or not
    private static final float ROOTS_DISTANCE = LILYPAD_HEIGHT - 1f;
    private static final float SHADER_ROOTS_DISTANCE = LILYPAD_HEIGHT * 0.265f - 1f;

    private static LilypadRenderer instance;

    private final ISpriteProvider roots = new SpriteSet(
        Tags.MOD_LEGACY_DOMAIN,
        "textures/blocks/better_lilypad_roots_",
        ".png");

    private final ISpriteProvider flowers = new SpriteSet(
        Tags.MOD_LEGACY_DOMAIN,
        "textures/blocks/better_lilypad_flower_",
        ".png");

    public static LilypadRenderer getInstance() {
        if (instance == null) {
            BetterFoliageMod.log.info("Registering Lilypad Renderer");
            instance = new LilypadRenderer();
        }

        return instance;
    }

    @Override
    public boolean isEligible(IBlockAccess world, int x, int y, int z) {
        return Configs.Lilypad.enabled && Configs.Blocks.lilypad.matches(world, x, y, z);
    }

    @Override
    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId,
        RenderBlocks renderer) {
        boolean hasShaderWind = false;
        try {
            hasShaderWind = ShaderProvider.applyShaderWind(ShaderProvider.WindType.Waves);

            final IRendererByType baseRenderer = (IRendererByType) renderer;

            boolean renderResult = baseRenderer.betterfoliage$renderBaseBlock(block, x, y, z);

            if (!renderResult) return false;

            Tessellator tess = Tessellator.instance;

            // Roots
            if (shouldRenderRoots(world, x, y, z, block)) {
                int coordHash = MathUtils.hashCoords(x, y - 1, z, 375);
                double xOffset = (double) x + MathUtils
                    .hashToRange(MathUtils.hash(coordHash + 1), -Configs.Lilypad.hOffset, Configs.Lilypad.hOffset);
                double zOffset = (double) z + MathUtils
                    .hashToRange(MathUtils.hash(coordHash + 2), -Configs.Lilypad.hOffset, Configs.Lilypad.hOffset);

                IIcon sprite = roots.getSpriteForCoord(x, y - 1, z);

                tess.setColorOpaque(0xFF, 0xFF, 0xFF);
                tess.setBrightness(Blocks.tallgrass.getMixedBrightnessForBlock(world, x, y - 1, z));

                float distance = hasShaderWind ? SHADER_ROOTS_DISTANCE : ROOTS_DISTANCE;
                renderer.drawCrossedSquares(sprite, xOffset, y + distance, zOffset, 1.0f);
            }

            // Flower
            int flowerHash = MathUtils.hashCoords(x, y, z, 375);
            if (shouldRenderFlower(block, flowerHash)) {
                double xOffset = x + MathUtils
                    .hashToRange(MathUtils.hash(flowerHash + 1), -Configs.Lilypad.hOffset, Configs.Lilypad.hOffset);
                double zOffset = z + MathUtils
                    .hashToRange(MathUtils.hash(flowerHash + 2), -Configs.Lilypad.hOffset, Configs.Lilypad.hOffset);

                IIcon sprite = flowers.getSpriteForCoord(x, y, z);

                final int flowerColor = GT5UIntegration
                    .applyPollutionTintFlower(RenderUtils.DEFAULT_COLOR_MULTIPLIER, x, z);
                tess.setColorOpaque_I(flowerColor);
                tess.setBrightness(Blocks.red_flower.getMixedBrightnessForBlock(world, x, y, z));

                renderer.drawCrossedSquares(sprite, xOffset, y + LILYPAD_HEIGHT, zOffset, Configs.Lilypad.flowerSize);
            }

            return true;
        } finally {
            ShaderProvider.resetShaderWind(hasShaderWind);
        }
    }

    private static boolean shouldRenderRoots(IBlockAccess world, int x, int y, int z, Block lilypad) {
        if (ManaMetalIntegration.lilypad.matchesNoMeta(lilypad)) {
            return ManaMetalIntegration.isLilypadRootMetaCorrect(world.getBlockMetadata(x, y, z));
        }
        return true;
    }

    private static boolean shouldRenderFlower(Block lilypad, int hash) {
        if (MathUtils.hashInverseLerp(hash) > Configs.Lilypad.flowerChance) return false;
        return !(GT6Integration.lilypad.matchesNoMeta(lilypad) || ManaMetalIntegration.lilypad.matchesNoMeta(lilypad));
    }
}
