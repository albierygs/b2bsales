package dev.albierygs.b2bSales.modules.company.repositories;

import dev.albierygs.b2bSales.modules.company.entities.CompanyEntity;
import dev.albierygs.b2bSales.modules.company.enums.CompanyStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CompanyRepository extends JpaRepository<CompanyEntity, UUID> {

	Optional<CompanyEntity> findByIdAndStatus(UUID id, CompanyStatus status);
}