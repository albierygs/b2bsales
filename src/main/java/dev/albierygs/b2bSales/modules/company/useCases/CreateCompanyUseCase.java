package dev.albierygs.b2bSales.modules.company.useCases;

import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyRequestDto;
import dev.albierygs.b2bSales.modules.company.entities.CompanyEntity;
import dev.albierygs.b2bSales.modules.company.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class CreateCompanyUseCase {

	@Autowired
	private CompanyRepository companyRepository;

	@Autowired
	private VerifyCnpjCompanyUseCase verifyCnpjCompanyUseCase;

	public CompanyEntity execute(CreateCompanyRequestDto requestDto) {
		var dataCnpj = verifyCnpjCompanyUseCase.execute(requestDto);

		CompanyEntity company = CompanyEntity.builder()
		                                     .email(requestDto.getEmail())
		                                     .cnpj(requestDto.getCnpj())
		                                     .roles(new HashSet<>(requestDto.getRoles()))
		                                     .legalName(requestDto.getLegalName())
		                                     .tradeName(requestDto.getTradeName())
		                                     .legalNature(dataCnpj.natureza_juridica())
		                                     .mainActivity(dataCnpj.cnae_fiscal_descricao()).build();

		return companyRepository.save(company);
	}
}
