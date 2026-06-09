package dev.albierygs.b2bSales.modules.company.useCases;

import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyProfileRequestDto;
import dev.albierygs.b2bSales.modules.company.entities.CompanyProfileEntity;
import dev.albierygs.b2bSales.modules.company.repositories.CompanyProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateCompanyProfileUseCase {

	@Autowired
	private CompanyProfileRepository companyProfileRepository;

	@Autowired
	private FindCompanyByIdUseCase findCompanyByIdUseCase;

	public CompanyProfileEntity execute(UUID id, CreateCompanyProfileRequestDto dto) {
		var company = findCompanyByIdUseCase.execute(id);

		var newProfile =
				CompanyProfileEntity.builder().company(company).logoUrl(dto.logoUrl()).phone(dto.phone())
				                    .description(
											dto.description()).instagramUrl(dto.instagramUrl())
				                    .linkedinUrl(dto.linkedinUrl())
				                    .build();

		return companyProfileRepository.save(newProfile);
	}
}
