package io.github.green552535.homecareapi.exposition.mapper;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import io.github.green552535.homecareapi.infrastructure.entity.BeneficiaireEntity;


public interface IBeneficiaireMapper {

    BeneficiaireEntity toEntity(final BeneficiaireRequest request);

    BeneficiaireResponse toResponse( final BeneficiaireEntity entity);
}
