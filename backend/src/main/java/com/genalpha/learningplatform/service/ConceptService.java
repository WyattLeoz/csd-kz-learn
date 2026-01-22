package com.genalpha.learningplatform.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.concept.ConceptRequest;
import com.genalpha.learningplatform.dto.concept.ConceptResponse;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.Concept;
import com.genalpha.learningplatform.model.ConceptStatus;
import com.genalpha.learningplatform.repository.ConceptRepository;

@Service
public class ConceptService {

    private final ConceptRepository conceptRepository;

    public ConceptService(ConceptRepository conceptRepository) {
        this.conceptRepository = conceptRepository;
    }

    @Transactional
    public ConceptResponse create(UUID userId, ConceptRequest request) {
        if (conceptRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException("Slug already exists");
        }
        Concept concept = new Concept();
        mapRequest(request, concept);
        concept.setStatus(ConceptStatus.DRAFT);
        concept.setCreatedBy(userId);
        return toResponse(conceptRepository.save(concept));
    }

    @Transactional
    public ConceptResponse update(UUID id, UUID userId, ConceptRequest request) {
        Concept concept = getEntity(id);
        if (!concept.getCreatedBy().equals(userId)) {
            throw new IllegalArgumentException("Only the author can update this concept");
        }
        mapRequest(request, concept);
        concept.setStatus(ConceptStatus.DRAFT);
        return toResponse(concept);
    }

    @Transactional
    public ConceptResponse submit(UUID id, UUID userId) {
        Concept concept = getEntity(id);
        if (!concept.getCreatedBy().equals(userId)) {
            throw new IllegalArgumentException("Only the author can submit this concept");
        }
        concept.setStatus(ConceptStatus.PENDING);
        return toResponse(concept);
    }

    @Transactional
    public ConceptResponse approve(UUID id) {
        Concept concept = getEntity(id);
        concept.setStatus(ConceptStatus.APPROVED);
        return toResponse(concept);
    }

    @Transactional
    public ConceptResponse reject(UUID id) {
        Concept concept = getEntity(id);
        concept.setStatus(ConceptStatus.REJECTED);
        return toResponse(concept);
    }

    @Transactional(readOnly = true)
    public List<ConceptResponse> listApproved() {
        return conceptRepository.findByStatus(ConceptStatus.APPROVED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ConceptResponse get(UUID id) {
        java.util.Objects.requireNonNull(id, "id");
        return toResponse(getEntity(id));
    }

    private Concept getEntity(UUID id) {
        java.util.Objects.requireNonNull(id, "id");
        return conceptRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Concept not found"));
    }

    private void mapRequest(ConceptRequest request, Concept concept) {
        concept.setTitle(request.getTitle());
        concept.setSlug(request.getSlug());
        concept.setDescription(request.getDescription());
        concept.setContent(request.getContent());
        concept.setCategory(request.getCategory());
        concept.setTags(request.getTags());
    }

    private ConceptResponse toResponse(Concept concept) {
        ConceptResponse response = new ConceptResponse();
        response.setId(concept.getId());
        response.setTitle(concept.getTitle());
        response.setSlug(concept.getSlug());
        response.setDescription(concept.getDescription());
        response.setContent(concept.getContent());
        response.setCategory(concept.getCategory());
        response.setTags(concept.getTags());
        response.setStatus(concept.getStatus());
        return response;
    }
}

