package mods.betterfoliage.client.integration;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;

public class IC2Integration {

    public static final BlockFilter rubberWoodFilter;

    static {
        if (Mod.IC2.isLoaded()) {
            BetterFoliageMod.log.info("Initializing mod integration: {}", Mod.IC2.modName);
        }
        rubberWoodFilter = BlockFilter.createClassOnlyFilter("ic2.core.block.BlockRubWood");
    }
}
