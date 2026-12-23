package mods.betterfoliage.client.integration;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;

/// Handles differently sized leaf blocks (bushes) from any mod, as long as they're centered on the ground.
public class BerryBushIntegration {

    private static final BlockFilter berryBush;

    static {
        BetterFoliageMod.log.info("Initializing mod integration for Berry Bushes");

        List<String> filterClasses = new ArrayList<>(4);

        if (Mod.NATURA.isLoaded()) {
            BetterFoliageMod.log.info("Initializing berry bush integration for {}", Mod.NATURA.modName);
            filterClasses.add("mods.natura.blocks.crops.BerryBush");
            filterClasses.add("mods.natura.blocks.crops.NetherBerryBush");
        }

        if (Mod.TCON.isLoaded()) {
            BetterFoliageMod.log.info("Initializing berry bush integration for {}", Mod.TCON.modName);
            filterClasses.add("tconstruct.world.blocks.OreberryBush");
        }

        if (Mod.MANAMETAL.isLoaded()) {
            BetterFoliageMod.log.info("Initializing berry bush integration for {}", Mod.MANAMETAL.modName);
            filterClasses.add("project.studio.manametalmod.blocks.BlockBerryBush");
        }

        if (filterClasses.isEmpty()) {
            BetterFoliageMod.log.info(
                "Skipping berry bush integration, no valid mods found: {}, {} or {}",
                Mod.NATURA.modName,
                Mod.TCON.modName,
                Mod.MANAMETAL.modName);
        }

        berryBush = BlockFilter.createClassOnlyFilter(filterClasses.toArray(new String[0]));
    }

    public static float getScaleMultiplier(final Block block) {
        // No need to getBlockBoundsMinY() because it's always 0 for this style of berry bush
        return berryBush.matchesNoMeta(block) ? (float) block.getBlockBoundsMaxY() : 1f;
    }

    public static double getVerticalCenter(final Block block) {
        // No need to getBlockBoundsMinY() because it's always 0 for this style of berry bush
        return berryBush.matchesNoMeta(block) ? block.getBlockBoundsMaxY() / 2.0 : 0.5;
    }
}
