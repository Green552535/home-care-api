package io.github.green552535.homecareapi.infrastructure.repository;

import io.github.green552535.homecareapi.infrastructure.entity.BeneficiaireEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaireRepository extends JpaRepository<BeneficiaireEntity, Long> {
}
