package dev.albierygs.b2bSales.modules.company.repositories;

import dev.albierygs.b2bSales.modules.company.entities.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyRepository extends JpaRepository<CompanyEntity, UUID> {

}