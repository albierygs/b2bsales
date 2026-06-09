package dev.albierygs.b2bSales.modules.company.repositories;

import dev.albierygs.b2bSales.modules.company.entities.CompanyProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyProfileRepository extends JpaRepository<CompanyProfileEntity, UUID> {
}