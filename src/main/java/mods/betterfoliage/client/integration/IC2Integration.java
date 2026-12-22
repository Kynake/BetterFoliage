package mods.betterfoliage.client.integration;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;
import mods.betterfoliage.config.blockfilters.BlockFilterEmpty;

public class IC2Integration {

    public static final BlockFilter rubberWoodFilter;

    static {
        BetterFoliageMod.log.info("Initializing mod integration: {}", Mod.IC2.modName);
        rubberWoodFilter = BlockFilter.createClassOnlyFilter("ic2.core.block.BlockRubWood");
        if (rubberWoodFilter instanceof BlockFilterEmpty) {
            BetterFoliageMod.log.error("Tried to access IC2Integration class without {} present!", Mod.IC2.modName);
        }
    }
}
