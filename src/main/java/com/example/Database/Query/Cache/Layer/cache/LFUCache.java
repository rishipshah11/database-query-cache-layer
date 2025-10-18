package com.example.Database.Query.Cache.Layer.cache;

import java.util.*;

public class LFUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> keyNode = new HashMap<>();
    private final Map<Integer, LinkedHashSet<K>> freqList = new HashMap<>();
    private int minFreq = 0;

    private static class Node<K, V> {
        K key; V val; int freq;
        Node(K k, V v) { key = k; val = v; freq = 1; }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public V get(K key) {
        if (!keyNode.containsKey(key)) return null;
        Node<K, V> node = keyNode.get(key);
        updateFreq(node);
        return node.val;
    }

    public void put(K key, V value) {
        if (capacity == 0) return;
        if (keyNode.containsKey(key)) {
            Node<K, V> node = keyNode.get(key);
            node.val = value;
            updateFreq(node);
            return;
        }
        if (keyNode.size() >= capacity) {
            K evict = freqList.get(minFreq).iterator().next();
            freqList.get(minFreq).remove(evict);
            keyNode.remove(evict);
        }
        Node<K, V> newNode = new Node<>(key, value);
        keyNode.put(key, newNode);
        freqList.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    private void updateFreq(Node<K, V> node) {
        int freq = node.freq;
        freqList.get(freq).remove(node.key);
        if (freq == minFreq && freqList.get(freq).isEmpty()) minFreq++;
        node.freq++;
        freqList.computeIfAbsent(node.freq, k -> new LinkedHashSet<>()).add(node.key);
    }

    public void remove(K key) {
        if (!keyNode.containsKey(key)) return;
        Node<K, V> node = keyNode.get(key);
        freqList.get(node.freq).remove(key);
        keyNode.remove(key);
    }
}

