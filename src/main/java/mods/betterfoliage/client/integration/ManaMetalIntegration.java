package mods.betterfoliage.client.integration;

import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;
import mods.betterfoliage.config.blockfilters.BlockFilterEmpty;
import mods.betterfoliage.config.blockfilters.BlockFilterSingleClass;
import mods.betterfoliage.utils.ClassUtils;

public class ManaMetalIntegration {

    public static final BlockFilter lilypad;
    public static final BlockFilter tappedMaple;

    static {
        BetterFoliageMod.log.info("Initializing mod integration: {}", Mod.MANAMETAL.modName);
        if (!Mod.MANAMETAL.isLoaded()) {
            BetterFoliageMod.log
                .error("Tried to access ManaMetalIntegration class without {} present!", Mod.MANAMETAL.modName);
            lilypad = BlockFilterEmpty.getInstance();
        } else {
            lilypad = new BlockFilterManaMetalLilypad();
        }
        tappedMaple = BlockFilter
            .createClassOnlyFilter("project.studio.manametalmod.produce.farming.BlockLogMapleSyrup");
    }

    private static class BlockFilterManaMetalLilypad extends BlockFilterSingleClass {

        private BlockFilterManaMetalLilypad() {
            super(ClassUtils.getClass("project.studio.manametalmod.blocks.BlockMossWater2"));
        }

        @Override
        public boolean matches(final IBlockAccess world, final int x, final int y, final int z) {
            return matches(world.getBlock(x, y, z), world.getBlockMetadata(x, y, z));
        }

        @Override
        public boolean matches(final Block block, final IBlockAccess world, final int x, final int y, final int z) {
            return matches(block, world.getBlockMetadata(x, y, z));
        }

        @Override
        public boolean matches(Block block, int metadata) {
            return metadata < 4 && matchesNoMeta(block);
        }
    }
}
