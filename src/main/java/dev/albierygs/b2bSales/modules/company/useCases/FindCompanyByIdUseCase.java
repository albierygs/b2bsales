package dev.albierygs.b2bSales.modules.company.useCases;

import dev.albierygs.b2bSales.exceptions.custom.EntityNotFoundException;
import dev.albierygs.b2bSales.modules.company.entities.CompanyEntity;
import dev.albierygs.b2bSales.modules.company.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FindCompanyByIdUseCase {

	@Autowired
	private CompanyRepository companyRepository;

	public CompanyEntity execute(UUID id) {
		return companyRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Company not found"));
	}
}
