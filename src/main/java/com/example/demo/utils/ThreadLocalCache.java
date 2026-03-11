package com.example.demo.utils;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ThreadLocalCache {

    private static final ThreadLocal<Map<String, Object>> threadLocalCache = ThreadLocal.withInitial(HashMap::new);

    public static void put(String key, Object value) {
        threadLocalCache.get().put(key, value);
    }

    public static Object get(String key) {
        return threadLocalCache.get().get(key);
    }

    public static void remove(String key) {
        threadLocalCache.get().remove(key);
    }

    public static void clear() {
        threadLocalCache.remove(); // This will clear the current thread's cache
    }
}
