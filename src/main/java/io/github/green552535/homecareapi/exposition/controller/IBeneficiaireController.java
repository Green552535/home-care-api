package io.github.green552535.homecareapi.exposition.controller;

import io.github.green552535.homecareapi.exposition.dto.request.BeneficiaireRequest;
import io.github.green552535.homecareapi.exposition.dto.response.BeneficiaireResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/beneficiaires")
public interface IBeneficiaireController {
    @PostMapping
    ResponseEntity<BeneficiaireResponse> create( @RequestBody final BeneficiaireRequest request);
}
