package mods.betterfoliage.config.blockfilters;

import java.util.List;

import net.minecraft.block.Block;

import mods.betterfoliage.BetterFoliageMod;
import mods.betterfoliage.utils.ClassUtils;

public abstract class BlockFilterRuleset extends BlockFilter {

    protected final FilterRule[] rules;
    protected final boolean requiresResourceReload;

    private static final boolean isFastUtilsLoaded;

    static {
        isFastUtilsLoaded = ClassUtils.isClassLoaded("it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap");

        if (isFastUtilsLoaded) {
            BetterFoliageMod.log.info("FastUtils found. Using optimized BlockFilterRuleset objects...");
        }
    }

    protected static BlockFilterRuleset getBestBlockFilter(List<FilterRule> rules, BlockFilterRuleset previous) {
        if (isFastUtilsLoaded) {
            return new BlockFilterRulesetFastUtils(rules, previous);
        }

        return new BlockFilterRulesetCached(rules, previous);
    }

    protected BlockFilterRuleset(List<FilterRule> rules, BlockFilterRuleset previous) {
        this.rules = rules.toArray(new FilterRule[0]);
        requiresResourceReload = isDifferentRuleOrderFromPrevious(previous);
    }

    public final boolean requiresReload() {
        return requiresResourceReload;
    }

    protected boolean computeRuleWithMeta(Block block, int metadata) {
        for (FilterRule rule : rules) {
            if (rule.matchesBlock(block, metadata)) return !rule.isBlockingRule;
        }
        return false;
    }

    protected boolean computeRuleNoMeta(Block block) {
        for (FilterRule rule : rules) {
            if (rule.matchesBlockAnyMeta(block)) return !rule.isBlockingRule;
        }
        return false;
    }

    protected final boolean isDifferentRuleOrderFromPrevious(BlockFilterRuleset prev) {
        if (prev == null) return false;
        if (prev.rules == null || rules.length > prev.rules.length) return true;

        int offset = 0;
        for (int i = 0; i < rules.length; i++) {

            FilterRule rule = rules[i];

            int prevIndex = i + offset;
            while (prevIndex < prev.rules.length) {
                FilterRule prevRule = prev.rules[prevIndex];
                if (rule.equalsRule(prevRule)) {
                    break;
                }

                offset++;
                prevIndex++;
            }

            if (prevIndex >= prev.rules.length) {
                // Did not match any previous rule
                return true;
            }
        }

        return false;
    }
}
