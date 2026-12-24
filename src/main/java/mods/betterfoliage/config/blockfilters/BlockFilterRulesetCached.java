package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.block.Block;

import mods.betterfoliage.utils.BlockUtils;

public class BlockFilterRulesetCached extends BlockFilterRuleset {

    private final Map<Integer, Boolean> metaCache;
    private final Map<Integer, Boolean> noMetaCache;

    protected BlockFilterRulesetCached(List<FilterRule> rules, BlockFilterRuleset previous) {
        super(rules, previous);
        metaCache = new ConcurrentHashMap<>();
        noMetaCache = new ConcurrentHashMap<>();
    }

    @Override
    public boolean matches(Block block, int metadata) {
        int key = BlockUtils.getBlockHash(block, metadata);
        Boolean res = metaCache.get(key);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleWithMeta(block, metadata);
        res = metaCache.putIfAbsent(key, value);
        return res != null ? res : value;
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        int key = Block.getIdFromBlock(block);
        Boolean res = noMetaCache.get(key);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleNoMeta(block);
        res = noMetaCache.putIfAbsent(key, value);
        return res != null ? res : value;
    }
}
