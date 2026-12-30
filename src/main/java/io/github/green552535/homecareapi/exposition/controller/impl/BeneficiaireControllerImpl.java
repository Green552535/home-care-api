package io.github.green552535.homecareapi.exposition.controller.impl;

import io.github.green552535.homecareapi.application.service.IBeneficiaireService;
import io.github.green552535.homecareapi.exposition.controller.IBeneficiaireController;
import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class BeneficiaireControllerImpl implements IBeneficiaireController {
    private final IBeneficiaireService service;

    @Override
    public ResponseEntity<BeneficiaireResponse> create(final BeneficiaireRequest request) {
        final BeneficiaireResponse response = service.createBeneficiaire(request);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @Override
    public ResponseEntity<BeneficiaireResponse> findBeneficiaireById(final Long id) {
        return ResponseEntity.ok(service.findBeneficiaireById(id));
    }

    @Override
    public ResponseEntity<List<BeneficiaireResponse>> getAllBeneficiaire() {
        return ResponseEntity.ok(service.findAllBeneficiaire());
    }

    @Override
    public ResponseEntity<BeneficiaireResponse> updateBeneficiaire(final BeneficiaireRequest request, final Long id) {
        final BeneficiaireResponse response = service.updateBeneficiaire(request, id);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> deleteBeneficiaire(final Long id) {
        service.deleteBeneficiaire(id);
        return ResponseEntity.noContent().build();
    }
}
