package com.example.lab2.cache;

import com.example.lab2.entity.TranslationRequest;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TranslationCache {

    private final Map<String, List<TranslationRequest>> cache = new HashMap<>();

    public List<TranslationRequest> get(String key) {
        return cache.get(key);
    }

    public void put(String key, List<TranslationRequest> value) {
        cache.put(key, value);
    }

    public boolean contains(String key) {
        return cache.containsKey(key);
    }
}
