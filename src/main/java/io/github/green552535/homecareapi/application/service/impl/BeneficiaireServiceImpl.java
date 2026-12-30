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

import java.util.List;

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
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Le bénéficiaire avec l'id " + id + " n'existe pas"));
        return mapper.toResponse(findById);
    }

    @Override
    public List<BeneficiaireResponse> findAllBeneficiaire() {
        List<BeneficiaireEntity> findAll = repository.findAll();
        return mapper.mapListToResponse(findAll);
    }

    @Override
    public BeneficiaireResponse updateBeneficiaire(BeneficiaireRequest request, Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Le bénéficiaire avec l'id " + id + " n'existe pas"));
        mapper.updateEntity(findById, request);
        BeneficiaireEntity savedEntity = repository.save(findById);
        return mapper.toResponse(savedEntity);
    }

    @Override
    public void deleteBeneficiaire(Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Le bénéficiaire avec l'id " + id + " n'existe pas"));
        repository.delete(findById);

    }
}
