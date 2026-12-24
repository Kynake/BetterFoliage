package mods.betterfoliage.utils;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;

import mods.betterfoliage.client.integration.GT5UIntegration;

public final class BlockUtils {

    public static boolean isSnow(Block block) {
        final Material material = block.getMaterial();
        return material == Material.snow || material == Material.craftedSnow;
    }

    public static boolean isWater(Block block) {
        return block.getMaterial() == Material.water;
    }

    public static int getStandardColorMultiplier(IBlockAccess world, int x, int y, int z) {
        return getStandardColorMultiplier(world, world.getBlock(x, y, z), x, y, z);
    }

    public static int getStandardColorMultiplier(IBlockAccess world, Block block, int x, int y, int z) {
        int color = block.colorMultiplier(world, x, y, z);
        return GT5UIntegration.applyPollutionTintStandard(color, block, x, z);
    }

    public static int getBlockHash(Block block, int metadata) {
        final int blockID = Block.blockRegistry.getIDForObject(block);

        // Both the ID and meta can only go up to an unsigned 16-bit int, even when using NotEnoughIDs,
        // So both can exactly fit in a 32-bit integer.
        return (blockID << 16) | (metadata & 0xFFFF);
    }
}
