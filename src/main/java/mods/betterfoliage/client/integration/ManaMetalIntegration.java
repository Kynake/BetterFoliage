package mods.betterfoliage.client.integration;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;

public class ManaMetalIntegration {

    public static final BlockFilter lilypad;

    static {
        if (Mod.MANAMETAL.isLoaded()) {
            BetterFoliageMod.log.info("Initializing mod integration: {}", Mod.MANAMETAL.modName);
        }

        lilypad = BlockFilter.createClassOnlyFilter("project.studio.manametalmod.blocks.BlockMossWater2");
    }

    public static boolean isLilypadRootMetaCorrect(int meta) {
        return meta < 4;
    }
}
