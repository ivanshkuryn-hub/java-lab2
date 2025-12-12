package com.example.lab2.repository;

import com.example.lab2.entity.TranslationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
public interface TranslationRequestRepository extends JpaRepository<TranslationRequest, Long> {


  @Query("""
           select distinct req
           from TranslationRequest req
           join req.results r
           where r.targetLang = :lang
           """)
    List<TranslationRequest> findRequestsByTargetLang(@Param("lang") String lang);
}