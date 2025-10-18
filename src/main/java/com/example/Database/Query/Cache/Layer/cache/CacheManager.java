package com.example.Database.Query.Cache.Layer.cache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CacheManager<K, V> {
    private static final Logger logger = LoggerFactory.getLogger(CacheManager.class);

    private final LRUCache<K, V> lruCache;
    private final LFUCache<K, V> lfuCache;
    private final CacheMetrics metrics;

    public CacheManager(int capacity) {
        this.lruCache = new LRUCache<>(capacity);
        this.lfuCache = new LFUCache<>(capacity);
        this.metrics = new CacheMetrics();
    }

    public V get(K key, String cacheType) {
        V value;
        switch (cacheType.toUpperCase()) {
            case "LRU" -> value = lruCache.get(key);
            case "LFU" -> value = lfuCache.get(key);
            default -> throw new IllegalArgumentException("Invalid cache type: " + cacheType);
        }

        if (value != null) {
            metrics.incrementHits();
            logger.info("Cache HIT [{}] for key: {}", cacheType, key);
        } else {
            metrics.incrementMisses();
            logger.warn("Cache MISS [{}] for key: {}", cacheType, key);
        }

        return value;
    }

    public void put(K key, V value, String cacheType) {
        switch (cacheType.toUpperCase()) {
            case "LRU" -> lruCache.put(key, value);
            case "LFU" -> lfuCache.put(key, value);
            default -> throw new IllegalArgumentException("Invalid cache type: " + cacheType);
        }
        logger.info("Cache PUT [{}] key: {}", cacheType, key);
    }

    public void invalidate(K key) {
        lruCache.remove(key);
        lfuCache.remove(key);
        logger.info("Cache INVALIDATED for key: {}", key);
    }

    public CacheMetrics getMetrics() {
        return metrics;
    }
}

