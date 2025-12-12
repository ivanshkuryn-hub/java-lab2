package com.example.lab2.repository;

import com.example.lab2.entity.TranslationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslationRequestRepository extends JpaRepository<TranslationRequest, Long> {
}

