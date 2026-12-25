package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;

import mods.betterfoliage.utils.BlockUtils;

public class BlockFilterRulesetCached extends BlockFilterRuleset {

    private final Map<Integer, Boolean> cache = new ConcurrentHashMap<>();

    protected BlockFilterRulesetCached(List<FilterRule> rules, BlockFilterRuleset previous) {
        super(rules, previous);
    }

    @Override
    public boolean matches(Block block, int metadata) {
        if (block instanceof BlockAir) return false;

        // When skipping Air blocks, keys here start at 0x0001_0000
        // (4 bytes for the BlockID, and 4 bytes for the meta)
        int key = BlockUtils.getBlockHash(block, metadata);
        Boolean res = cache.get(key);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleWithMeta(block, metadata);
        res = cache.putIfAbsent(key, value);
        return res != null ? res : value;
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        if (block instanceof BlockAir) return false;

        // Max key value here is 0x0000_FFFF, since we ignore metadata,
        // so this will never collide with the keys from the method above.
        int key = Block.getIdFromBlock(block);
        Boolean res = cache.get(key);
        if (res != null) {
            return res;
        }

        boolean value = computeRuleNoMeta(block);
        res = cache.putIfAbsent(key, value);
        return res != null ? res : value;
    }
}
