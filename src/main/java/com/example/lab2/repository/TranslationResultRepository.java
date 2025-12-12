package com.example.lab2.repository;

import com.example.lab2.entity.TranslationResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslationResultRepository extends JpaRepository<TranslationResult, Long> {
}
