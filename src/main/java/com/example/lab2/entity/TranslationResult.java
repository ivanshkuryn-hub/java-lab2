package com.example.lab2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "translation_results")
public class TranslationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String targetLang;
    private String translatedText;

    @ManyToOne
    @JoinColumn(name = "request_id")
    @JsonIgnore
    private TranslationRequest request;

    public TranslationResult() {}

    public TranslationResult(String targetLang, String translatedText, TranslationRequest request) {
        this.targetLang = targetLang;
        this.translatedText = translatedText;
        this.request = request;
    }

    public Long getId() { return id; }

    public String getTargetLang() { return targetLang; }
    public void setTargetLang(String targetLang) { this.targetLang = targetLang; }

    public String getTranslatedText() { return translatedText; }
    public void setTranslatedText(String translatedText) { this.translatedText = translatedText; }

    public TranslationRequest getRequest() { return request; }
    public void setRequest(TranslationRequest request) { this.request = request; }
}

