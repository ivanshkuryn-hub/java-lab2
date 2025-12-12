package com.example.lab2.controller;

import com.example.lab2.entity.TranslationRequest;
import com.example.lab2.entity.TranslationResult;
import com.example.lab2.repository.TranslationRequestRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/translations")
public class TranslationController {

    private final TranslationRequestRepository repository;

    public TranslationController(TranslationRequestRepository repository) {
        this.repository = repository;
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
    return repository.findRequestsByTargetLang(targetLang);
    }

}
