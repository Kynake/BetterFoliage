package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.block.Block;

import mods.betterfoliage.utils.BlockUtils;

public class BlockFilterSet extends BlockFilterResources {

    // TODO consider using fastutils
    private final Map<Integer, Boolean> blockCache;
    private final BlockFilter.BlockFilterRule[] rules;

    private final boolean requiresResourceReload;

    protected BlockFilterSet(List<BlockFilter.BlockFilterRule> rules, BlockFilterResources previous) {
        this.rules = rules.toArray(new BlockFilter.BlockFilterRule[0]);
        requiresResourceReload = isDifferentRuleOrderFromPrevious(previous);
        blockCache = new ConcurrentHashMap<>();
    }

    @Override
    public boolean matches(Block block, int metadata) {
        final int metaKey = BlockUtils.getBlockHash(block, metadata);
        Boolean res = blockCache.get(metaKey);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleCache(block, metadata);
        res = blockCache.putIfAbsent(metaKey, value);
        return res != null ? res : value;
    }

    protected boolean computeRuleCache(Block block, int metadata) {
        for (BlockFilter.BlockFilterRule rule : rules) {
            if (rule.matchesBlock(block, metadata)) return !rule.isBlockingRule;
        }
        return false;
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        for (BlockFilter.BlockFilterRule rule : rules) {
            if (rule.matchesBlockAnyMeta(block)) {
                return !rule.isBlockingRule;
            }
        }

        return false;
    }

    private boolean isDifferentRuleOrderFromPrevious(BlockFilterResources previousFilter) {
        if (previousFilter == null) return false;
        if (!(previousFilter instanceof BlockFilterSet prev)) return true;
        if (prev.rules == null || rules.length > prev.rules.length) return true;

        int offset = 0;
        for (int i = 0; i < rules.length; i++) {

            BlockFilter.BlockFilterRule rule = rules[i];

            int prevIndex = i + offset;
            while (prevIndex < prev.rules.length) {
                BlockFilter.BlockFilterRule prevRule = prev.rules[prevIndex];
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

    @Override
    public boolean requiresReload() {
        return requiresResourceReload;
    }
}
