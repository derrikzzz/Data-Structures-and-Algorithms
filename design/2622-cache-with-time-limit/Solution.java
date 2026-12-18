// LeetCode 2622. Cache With Time Limit
//
// Write a class that lets you get and set key-value pairs, where each key has a time
// until expiration (in milliseconds).
//   set(key, value, duration): stores the pair, expiring after `duration` ms. Returns true
//                              if an un-expired entry with the same key already existed
//                              (its value and duration are overwritten), false otherwise.
//   get(key):                  returns the value if the key exists and is un-expired, else -1.
//   count():                   returns the number of un-expired keys.
//
// Constraints: 0 <= key, value <= 10^9; 0 <= duration <= 1000; 1 <= total method calls <= 100.

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class TimeLimitedCache {
    private static class Entry {
        int value;
        long expiresAt;

        Entry(int value, long expiresAt) {
            this.value = value;
            this.expiresAt = expiresAt;
        }
    }

    private final Map<Integer, Entry> cache = new HashMap<>();

    private Entry getLive(int key) {
        Entry entry = cache.get(key);

        if (entry == null) {
            return null;
        }

        if (entry.expiresAt <= System.currentTimeMillis()) {
            cache.remove(key);
            return null;
        }

        return entry;
    }

    public boolean set(int key, int value, int duration) {
        boolean existed = getLive(key) != null;
        cache.put(key, new Entry(value, System.currentTimeMillis() + duration));
        return existed;
    }

    public int get(int key) {
        Entry entry = getLive(key);
        return entry == null ? -1 : entry.value;
    }

    public int count() {
        long now = System.currentTimeMillis();
        cache.values().removeIf(e -> e.expiresAt <= now);
        return cache.size();
    }
}

public class Solution {
    public static void main(String[] args) throws InterruptedException {
        TimeLimitedCache cache = new TimeLimitedCache();
        System.out.println(cache.set(1, 42, 100) + " (expected false)");
        System.out.println(cache.get(1) + " (expected 42)");
        System.out.println(cache.count() + " (expected 1)");
        System.out.println(cache.set(1, 50, 100) + " (expected true)");
        System.out.println(cache.get(1) + " (expected 50)");

        Thread.sleep(150);
        System.out.println(cache.get(1) + " (expected -1)");
        System.out.println(cache.count() + " (expected 0)");
        System.out.println(cache.set(1, 7, 50) + " (expected false)");
    }
}
