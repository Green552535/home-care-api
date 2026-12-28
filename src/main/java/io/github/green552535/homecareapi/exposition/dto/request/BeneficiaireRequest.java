package io.github.green552535.homecareapi.exposition.dto.request;

import java.time.LocalDate;

public record BeneficiaireRequest(String nom, String prenom, LocalDate dateNaissance, String adresse, String telephone,
                                  String email) {
}
