package io.github.green552535.homecareapi.exposition.dto.response;

import java.time.LocalDate;

public record BeneficiaireResponse(Long id, String nom, String prenom, LocalDate dateNaissance, String adresse, String telephone,
                                   String email) {
}
