package mods.betterfoliage.config.blockfilters;

import net.minecraft.block.Block;

public class BlockFilterEmpty extends BlockFilter {

    private static final BlockFilterEmpty instance = new BlockFilterEmpty();

    private BlockFilterEmpty() {}

    public static BlockFilterEmpty getInstance() {
        return instance;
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
