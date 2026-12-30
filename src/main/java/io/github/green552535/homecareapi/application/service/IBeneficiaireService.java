package io.github.green552535.homecareapi.application.service;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;

import java.util.List;

public interface IBeneficiaireService {

    BeneficiaireResponse createBeneficiaire(final BeneficiaireRequest request);

    BeneficiaireResponse findBeneficiaireById(final Long id);

    List<BeneficiaireResponse> findAllBeneficiaire();

    BeneficiaireResponse updateBeneficiaire(final BeneficiaireRequest request, final Long id);

    void deleteBeneficiaire(final Long id);
}
