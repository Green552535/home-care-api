package io.github.green552535.homecareapi.exposition.controller;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/beneficiaires")
public interface IBeneficiaireController {
    @PostMapping
    ResponseEntity<BeneficiaireResponse> create(@RequestBody final BeneficiaireRequest request);

    @GetMapping("/{id}")
    ResponseEntity<BeneficiaireResponse> findBeneficiaireById(@PathVariable("id") final Long id);

    @GetMapping()
    ResponseEntity<List<BeneficiaireResponse>> getAllBeneficiaire();

    @PutMapping("/{id}")
    ResponseEntity<BeneficiaireResponse> updateBeneficiaire(@RequestBody final BeneficiaireRequest request, @PathVariable("id") final Long id);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteBeneficiaire(@PathVariable("id") final Long id);
}
