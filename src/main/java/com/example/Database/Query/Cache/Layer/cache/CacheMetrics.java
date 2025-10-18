package com.example.Database.Query.Cache.Layer.cache;

public class CacheMetrics {
    private long hits;
    private long misses;

    public synchronized void incrementHits() { hits++; }
    public synchronized void incrementMisses() { misses++; }

    public long getHits() { return hits; }
    public long getMisses() { return misses; }

    @Override
    public String toString() {
        return "CacheMetrics{" +
                "hits=" + hits +
                ", misses=" + misses +
                '}';
    }
}

