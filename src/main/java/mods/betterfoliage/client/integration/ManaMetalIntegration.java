package mods.betterfoliage.client.integration;

import net.minecraft.world.IBlockAccess;

import project.studio.manametalmod.blocks.BlockMossWater2;
import project.studio.manametalmod.produce.farming.BlockLogMapleSyrup;

public class ManaMetalIntegration {

    public static boolean isManaMetalLilypad(IBlockAccess world, int x, int y, int z) {
        return world.getBlock(x, y, z) instanceof BlockMossWater2;
    }

    public static boolean isManaMetalLilypadMetadataCorrect(IBlockAccess world, int x, int y, int z) {
        return world.getBlockMetadata(x, y, z) < 4;
    }

    public static boolean isManaMetalTappedMapleLog(IBlockAccess world, int x, int y, int z) {
        return world.getBlock(x, y, z) instanceof BlockLogMapleSyrup;
    }
}
