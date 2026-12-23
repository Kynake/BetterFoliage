package mods.betterfoliage.config.blockfilters;

import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;

public final class BlockFilterEmpty extends BlockFilter {

    private static final BlockFilterEmpty instance = new BlockFilterEmpty();

    private BlockFilterEmpty() {}

    public static BlockFilterEmpty getInstance() {
        return instance;
    }

    @Override
    public boolean matches(final IBlockAccess world, final int x, final int y, final int z) {
        return false;
    }

    @Override
    public boolean matches(final Block block, final IBlockAccess world, final int x, final int y, final int z) {
        return false;
    }

    @Override
    public boolean matches(Block block, int metadata) {
        return false;
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        return false;
    }
}
