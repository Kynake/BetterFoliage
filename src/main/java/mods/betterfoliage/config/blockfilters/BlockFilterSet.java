package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.block.Block;

public class BlockFilterSet extends BlockFilterReloadable {

    // TODO consider using fastutils
    private final Map<Long, Boolean> blockCache;
    private final List<BlockFilterRule> rules;

    private final boolean requiresResourceReload;

    protected BlockFilterSet(List<BlockFilterRule> rules, BlockFilterReloadable previous) {
        this.rules = rules;
        requiresResourceReload = isDifferentRuleOrderFromPrevious(previous);
        blockCache = new ConcurrentHashMap<>();
    }

    @Override
    public boolean matches(Block block, int metadata) {
        final int blockID = Block.blockRegistry.getIDForObject(block);
        final Long metaKey = (((long) blockID) << Integer.SIZE) | (metadata & 0xFFFFFFFFL);

        Boolean res = blockCache.get(metaKey);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleCache(block, metadata);
        res = blockCache.putIfAbsent(metaKey, value);
        return res != null ? res : value;
    }

    protected boolean computeRuleCache(Block block, int metadata) {
        for (BlockFilterRule rule : rules) {
            if (rule.matchesBlock(block, metadata)) return !rule.isBlockingRule;
        }
        return false;
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        for (BlockFilterRule rule : rules) {
            if (rule.matchesBlockAnyMeta(block)) {
                return !rule.isBlockingRule;
            }
        }

        return false;
    }

    private boolean isDifferentRuleOrderFromPrevious(BlockFilterReloadable previousFilter) {
        if (previousFilter == null) return false;
        if (!(previousFilter instanceof BlockFilterSet prev)) return true;
        if (prev.rules == null || rules.size() > prev.rules.size()) return true;

        int offset = 0;
        for (int i = 0; i < rules.size(); i++) {

            BlockFilterRule rule = rules.get(i);

            int prevIndex = i + offset;
            while (prevIndex < prev.rules.size()) {
                BlockFilterRule prevRule = prev.rules.get(prevIndex);
                if (rule.equalsRule(prevRule)) {
                    break;
                }

                offset++;
                prevIndex++;
            }

            if (prevIndex >= prev.rules.size()) {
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
