package com.genalpha.learningplatform.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.Concept;
import com.genalpha.learningplatform.model.ConceptStatus;

public interface ConceptRepository extends JpaRepository<Concept, UUID> {
    Optional<Concept> findBySlug(String slug);
    List<Concept> findByStatus(ConceptStatus status);
    boolean existsBySlug(String slug);
}




