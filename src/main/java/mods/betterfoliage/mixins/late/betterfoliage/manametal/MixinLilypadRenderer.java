package mods.betterfoliage.mixins.late.betterfoliage.manametal;

import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.IBlockAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import mods.betterfoliage.client.integration.ManaMetalIntegration;
import mods.betterfoliage.client.render.features.LilypadRenderer;

@SuppressWarnings("UnusedMixin")
@Mixin(LilypadRenderer.class)
public class MixinLilypadRenderer {

    @WrapWithCondition(
        method = "renderWorldBlock",
        at = @At(
            value = "INVOKE",
            target = "Lmods/betterfoliage/client/render/features/LilypadRenderer;renderRoots(Lnet/minecraft/world/IBlockAccess;IIILnet/minecraft/client/renderer/RenderBlocks;Lnet/minecraft/client/renderer/Tessellator;)V"),
        remap = false,
        require = 1)
    private boolean betterfoliage$manametalOverrideRoots(LilypadRenderer instance, IBlockAccess world, int x, int y,
        int z, RenderBlocks renderer, Tessellator tess) {
        return !ManaMetalIntegration.isManaMetalLilypad(world, x, y, z)
            || ManaMetalIntegration.isManaMetalLilypadMetadataCorrect(world, x, y, z);
    }

    @WrapWithCondition(
        method = "renderWorldBlock",
        at = @At(
            value = "INVOKE",
            target = "Lmods/betterfoliage/client/render/features/LilypadRenderer;renderFlower(Lnet/minecraft/world/IBlockAccess;IIILnet/minecraft/client/renderer/RenderBlocks;Lnet/minecraft/client/renderer/Tessellator;)V"),
        remap = false,
        require = 1)
    private boolean betterfoliage$manametalOverrideFlower(LilypadRenderer instance, IBlockAccess world, int x, int y,
        int z, RenderBlocks renderer, Tessellator tess) {
        return !ManaMetalIntegration.isManaMetalLilypad(world, x, y, z);
    }
}
