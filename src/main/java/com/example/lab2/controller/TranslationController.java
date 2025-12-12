package com.example.lab2.controller;

import com.example.lab2.entity.TranslationRequest;
import com.example.lab2.entity.TranslationResult;
import com.example.lab2.repository.TranslationRequestRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.lab2.cache.TranslationCache;




@RestController
@RequestMapping("/api/translations")
public class TranslationController {

    private final TranslationRequestRepository repository;
    private final TranslationCache cache;

    public TranslationController(TranslationRequestRepository repository, TranslationCache cache) {
    this.repository = repository;
    this.cache = cache;
}


    @PostMapping
    public TranslationRequest create() {
        TranslationRequest request =
                new TranslationRequest("Hello", "en");

        TranslationResult result =
                new TranslationResult("ru", "Привет", request);

        request.getResults().add(result);

        return repository.save(request);
    }

    @GetMapping("/{id}")
    public TranslationRequest get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }
    @GetMapping("/search")
public List<TranslationRequest> search(@RequestParam String targetLang) {

    if (cache.contains(targetLang)) {
        System.out.println("CACHE HIT: " + targetLang);
        return cache.get(targetLang);
    }

    System.out.println("CACHE MISS: " + targetLang);
    List<TranslationRequest> result = repository.findRequestsByTargetLang(targetLang);
    cache.put(targetLang, result);
    return result;
}


}
