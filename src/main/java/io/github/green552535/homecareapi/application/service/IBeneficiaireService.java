package io.github.green552535.homecareapi.application.service;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;

public interface IBeneficiaireService {

    BeneficiaireResponse createBeneficiaire(final BeneficiaireRequest request);

    BeneficiaireResponse findBeneficiaireById(final Long id);
}
