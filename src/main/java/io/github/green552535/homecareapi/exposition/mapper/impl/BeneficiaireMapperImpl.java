package io.github.green552535.homecareapi.exposition.mapper.impl;


import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import io.github.green552535.homecareapi.exposition.mapper.IBeneficiaireMapper;
import io.github.green552535.homecareapi.infrastructure.entity.BeneficiaireEntity;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class BeneficiaireMapperImpl implements IBeneficiaireMapper {

    @Override
    public BeneficiaireEntity toEntity(BeneficiaireRequest request) {
        return BeneficiaireEntity.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .dateNaissance(request.dateNaissance())
                .adresse(request.adresse())
                .telephone(request.telephone())
                .email(request.email()).build();
    }

    @Override
    public BeneficiaireResponse toResponse(BeneficiaireEntity entity) {
        return new BeneficiaireResponse(
                entity.getId(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getDateNaissance(),
                entity.getAdresse(),
                entity.getTelephone(),
                entity.getEmail());
    }

    @Override
    public List<BeneficiaireResponse> mapListToResponse(List<BeneficiaireEntity> listEntity) {
        return listEntity.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void updateEntity(BeneficiaireEntity entity, BeneficiaireRequest request) {
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setDateNaissance(request.dateNaissance());
        entity.setAdresse(request.adresse());
        entity.setTelephone(request.telephone());
        entity.setEmail(request.email());
    }
}
