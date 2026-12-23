package mods.betterfoliage.client.integration;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nullable;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.config.blockfilters.BlockFilter;
import mods.betterfoliage.config.blockfilters.BlockFilterEmpty;

/// Handles modded logs that are always vertical and directionality has nothing to do with its metadata.
public class VerticalLogIntegration {

    public static final BlockFilter normalTreeHole;

    static {
        BetterFoliageMod.log.info("Initializing mod integration for Vertical Logs");

        List<String> filterClasses = new ArrayList<>(2);

        if (Mod.IC2.isLoaded()) {
            BetterFoliageMod.log.info("Initializing vertical logs for {}", Mod.IC2.modName);
            filterClasses.add("ic2.core.block.BlockRubWood");
        }

        if (Mod.MANAMETAL.isLoaded()) {
            BetterFoliageMod.log.info("Initializing vertical logs for {}", Mod.MANAMETAL.modName);
            filterClasses.add("project.studio.manametalmod.produce.farming.BlockLogMapleSyrup");
        }

        normalTreeHole = BlockFilter.createClassOnlyFilter(filterClasses.toArray(new String[0]));

        if (normalTreeHole instanceof BlockFilterEmpty) {
            BetterFoliageMod.log.info(
                "Skipping normal vertical log integration, no valid mods found: {} or {}",
                Mod.IC2.modName,
                Mod.MANAMETAL.modName);
        }
    }

    public static @Nullable IIcon getConnectorSideSprite(RenderBlocks renderer, Block block, IBlockAccess world, int x,
        int y, int z, int side) {
        // For up only logs, the connector should use the generic side texture (which should ignore tapped holes)
        if (normalTreeHole.matches(block, world, x, y, z)) {
            return renderer.getBlockIconFromSide(block, side);
        }

        // Same as above with special treatment for GregTech 6
        if (GT6Integration.treeHole.matches(block, world, x, y, z)) {
            return GT6Integration.getTreeHoleDefaultSprite(world, x, y, z);
        }

        return null;
    }
}
