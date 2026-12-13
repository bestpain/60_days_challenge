package collections.q2.linkedhashmap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> {

    private static final float LOAD_FACTOR = 0.75F;

    private final LinkedHashMap<K,V> cache;

    public LRUCache(int capacity){
        cache = new LinkedHashMap<>(capacity, LOAD_FACTOR , true){
            @Override
            protected boolean removeEldestEntry(Map.Entry<K,V> entry){
                return size() > capacity;
            }
        };
    }

    public V get(K key){
        return cache.get(key);
    }

    public V put(K key, V value){
        return cache.put(key, value);
    }

    @Override
    public String toString() {
        return "LRUCache{" +
                "cache=" + cache +
                '}';
    }
}
