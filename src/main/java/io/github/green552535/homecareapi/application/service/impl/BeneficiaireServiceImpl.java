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
    private static final String BENEFICIAIRE_NOT_FOUND_MESSAGE_1 = "Le bénéficiaire avec l'id ";
    private static final String BENEFICIAIRE_NOT_FOUND_MESSAGE_2 = " n'existe pas";


    @Override
    public BeneficiaireResponse createBeneficiaire(BeneficiaireRequest request) {
        BeneficiaireEntity savedEntity = repository.save(mapper.toEntity(request));
        return mapper.toResponse(savedEntity);
    }

    @Override
    public BeneficiaireResponse findBeneficiaireById(Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(BENEFICIAIRE_NOT_FOUND_MESSAGE_1 + id + BENEFICIAIRE_NOT_FOUND_MESSAGE_2));
        return mapper.toResponse(findById);
    }

    @Override
    public List<BeneficiaireResponse> findAllBeneficiaire() {
        List<BeneficiaireEntity> findAll = repository.findAll();
        return mapper.mapListToResponse(findAll);
    }

    @Override
    public BeneficiaireResponse updateBeneficiaire(BeneficiaireRequest request, Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(BENEFICIAIRE_NOT_FOUND_MESSAGE_1 + id + BENEFICIAIRE_NOT_FOUND_MESSAGE_2));
        mapper.updateEntity(findById, request);
        BeneficiaireEntity savedEntity = repository.save(findById);
        return mapper.toResponse(savedEntity);
    }

    @Override
    public void deleteBeneficiaire(Long id) {
        BeneficiaireEntity findById = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(BENEFICIAIRE_NOT_FOUND_MESSAGE_1 + id + BENEFICIAIRE_NOT_FOUND_MESSAGE_2));
        repository.delete(findById);

    }
}
