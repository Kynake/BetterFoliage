package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import net.minecraft.block.Block;

import it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap;
import mods.betterfoliage.utils.BlockUtils;

public class BlockFilterRulesetFastUtils extends BlockFilterRuleset {

    private final Int2BooleanOpenHashMap metaCache;
    private final Int2BooleanOpenHashMap noMetaCache;

    private final ReadWriteLock metaCacheLock = new ReentrantReadWriteLock();
    private final ReadWriteLock noMetaCacheLock = new ReentrantReadWriteLock();

    protected BlockFilterRulesetFastUtils(List<FilterRule> rules, BlockFilterRuleset previous) {
        super(rules, previous);
        metaCache = new Int2BooleanOpenHashMap();
        noMetaCache = new Int2BooleanOpenHashMap();
    }

    @Override
    public boolean matches(Block block, int metadata) {
        int key = BlockUtils.getBlockHash(block, metadata);

        metaCacheLock.readLock()
            .lock();
        try {
            if (metaCache.containsKey(key)) return metaCache.get(key);
        } finally {
            metaCacheLock.readLock()
                .unlock();
        }

        boolean res = computeRuleWithMeta(block, metadata);

        metaCacheLock.writeLock()
            .lock();
        try {
            metaCache.put(key, res);
            return res;
        } finally {
            metaCacheLock.writeLock()
                .unlock();
        }
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        int key = Block.getIdFromBlock(block);

        noMetaCacheLock.readLock()
            .lock();
        try {
            if (noMetaCache.containsKey(key)) return noMetaCache.get(key);
        } finally {
            noMetaCacheLock.readLock()
                .unlock();
        }

        boolean res = computeRuleNoMeta(block);

        noMetaCacheLock.writeLock()
            .lock();
        try {
            noMetaCache.put(key, res);
            return res;
        } finally {
            noMetaCacheLock.writeLock()
                .unlock();
        }
    }
}
