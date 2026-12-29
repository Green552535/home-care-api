package io.github.green552535.homecareapi.application.service.impl;

import io.github.green552535.homecareapi.application.exception.ResourceNotFoundException;
import io.github.green552535.homecareapi.application.service.IBeneficiaireService;
import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import io.github.green552535.homecareapi.exposition.mapper.IBeneficiaireMapper;
import io.github.green552535.homecareapi.infrastructure.entity.BeneficiaireEntity;
import io.github.green552535.homecareapi.infrastructure.repository.BeneficiaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BeneficiaireServiceImpl implements IBeneficiaireService {
    private final IBeneficiaireMapper mapper;
    private final BeneficiaireRepository repository;

    @Override
    public BeneficiaireResponse createBeneficiaire(BeneficiaireRequest request) {
        BeneficiaireEntity savedEntity = repository.save(mapper.toEntity(request));
        return mapper.toResponse(savedEntity);
    }

    @Override
    public BeneficiaireResponse findBeneficiaireById(Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Le bénéficiaire avec l'id " + id + " n'existe pas "));
        return mapper.toResponse(findById);
    }
}
