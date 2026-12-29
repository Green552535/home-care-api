package io.github.green552535.homecareapi.exposition.controller;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/beneficiaires")
public interface IBeneficiaireController {
    @PostMapping
    ResponseEntity<BeneficiaireResponse> create(@RequestBody final BeneficiaireRequest request);

    @GetMapping("/{id}")
    ResponseEntity<BeneficiaireResponse> findBeneficiaireById(@PathVariable("id") final Long id);
}
