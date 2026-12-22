package mods.betterfoliage.mixins.late.betterfoliage.manametal;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import mods.betterfoliage.client.integration.ManaMetalIntegration;
import mods.betterfoliage.client.render.features.LogRenderer;

@SuppressWarnings("UnusedMixin")
@Mixin(LogRenderer.class)
public class MixinLogRenderer {

    @WrapMethod(method = "determineLogAxis", remap = false, require = 1)
    private static ForgeDirection betterfoliage$manametalOverrideLogAxis(IBlockAccess world, int x, int y, int z,
        Operation<ForgeDirection> original) {
        return ManaMetalIntegration.isManaMetalTappedMapleLog(world, x, y, z) ? ForgeDirection.UP
            : original.call(world, x, y, z);
    }

    @WrapMethod(method = "getConnectorSprite", remap = false, require = 1)
    private static IIcon betterfoliage$ic2OverrideConnectorSprite(RenderBlocks renderer, IBlockAccess world,
        Block block, int x, int y, int z, ForgeDirection side, Operation<IIcon> original) {
        return ManaMetalIntegration.isManaMetalTappedMapleLog(world, x, y, z)
            ? renderer.getBlockIconFromSide(block, side.ordinal())
            : original.call(renderer, world, block, x, y, z, side);
    }
}
