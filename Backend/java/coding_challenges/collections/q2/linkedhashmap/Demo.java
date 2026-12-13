package collections.q2.linkedhashmap;

import java.util.LinkedHashMap;
import java.util.Map;

// Implement a small cache using:LinkedHashMap
public class Demo {
    public static void main(String[] args) {
        LinkedHashMap<Character, Integer> lru = new LinkedHashMap<>(3, 0.75F, true){
            @Override
            protected boolean removeEldestEntry(Map.Entry<Character, Integer> eldest) {
                return size() > 3;
            }
        };

        // BEST APPROACH
        LRUCache<Character, Integer> myLruCache = new LRUCache<>(3);
        myLruCache.put('A', 1);
        myLruCache.put('B', 2);
        myLruCache.put('C', 3);

        myLruCache.get('A');
//        insertIntoLRU(lru, Map.entry('D', 4));

        myLruCache.put('D', 4);
        myLruCache.put('E',5);
        System.out.println(myLruCache);
    }

    public static Integer insertIntoLRU(LinkedHashMap<Character, Integer> lru, Map.Entry<Character, Integer> value) {
        if (lru.size() >= 3) {
            Map.Entry<Character, Integer> firstEntry = lru.firstEntry();
            lru.remove(firstEntry.getKey());
        }

        return lru.put(value.getKey(), value.getValue());
    }
}
