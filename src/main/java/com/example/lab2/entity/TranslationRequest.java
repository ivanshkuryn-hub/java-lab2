package com.example.lab2.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "translation_requests")
public class TranslationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "source_text", nullable = false)
    private String sourceText;

    @Column(name = "source_lang", nullable = false)
    private String sourceLang;

    @OneToMany(
            mappedBy = "request",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private List<TranslationResult> results = new ArrayList<>();

    public TranslationRequest() {
    }

    public TranslationRequest(String sourceText, String sourceLang) {
        this.sourceText = sourceText;
        this.sourceLang = sourceLang;
    }

    public Long getId() {
        return id;
    }

    public String getSourceText() {
        return sourceText;
    }

    public void setSourceText(String sourceText) {
        this.sourceText = sourceText;
    }

    public String getSourceLang() {
        return sourceLang;
    }

    public void setSourceLang(String sourceLang) {
        this.sourceLang = sourceLang;
    }

    public List<TranslationResult> getResults() {
        return results;
    }

    public void setResults(List<TranslationResult> results) {
        this.results = results;
    }

    public void addResult(TranslationResult result) {
        results.add(result);
        result.setRequest(this);
    }
}
