package mods.betterfoliage.config.blockfilters;

import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;

import it.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap;
import mods.betterfoliage.utils.BlockUtils;

public class BlockFilterRulesetFastUtils extends BlockFilterRuleset {

    private final Int2BooleanOpenHashMap cache = new Int2BooleanOpenHashMap();
    private final ReadWriteLock cacheLock = new ReentrantReadWriteLock();

    protected BlockFilterRulesetFastUtils(List<FilterRule> rules, BlockFilterRuleset previous) {
        super(rules, previous);
    }

    @Override
    public boolean matches(Block block, int metadata) {
        if (block instanceof BlockAir) return false;

        // When skipping Air blocks, keys here start at 0x0001_0000
        // (4 bytes for the BlockID, and 4 bytes for the meta)
        int key = BlockUtils.getBlockHash(block, metadata);

        cacheLock.readLock()
            .lock();
        try {
            if (cache.containsKey(key)) return cache.get(key);
        } finally {
            cacheLock.readLock()
                .unlock();
        }

        boolean res = computeRuleWithMeta(block, metadata);

        cacheLock.writeLock()
            .lock();
        try {
            cache.put(key, res);
            return res;
        } finally {
            cacheLock.writeLock()
                .unlock();
        }
    }

    @Override
    public boolean matchesNoMeta(Block block) {
        if (block instanceof BlockAir) return false;

        // Max key value here is 0x0000_FFFF, since we ignore metadata,
        // so this will never collide with the keys from the method above.
        int key = Block.getIdFromBlock(block);

        cacheLock.readLock()
            .lock();
        try {
            if (cache.containsKey(key)) return cache.get(key);
        } finally {
            cacheLock.readLock()
                .unlock();
        }

        boolean res = computeRuleNoMeta(block);

        cacheLock.writeLock()
            .lock();
        try {
            cache.put(key, res);
            return res;
        } finally {
            cacheLock.writeLock()
                .unlock();
        }
    }
}
