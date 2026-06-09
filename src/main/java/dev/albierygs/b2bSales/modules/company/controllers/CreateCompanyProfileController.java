package dev.albierygs.b2bSales.modules.company.controllers;

import dev.albierygs.b2bSales.exceptions.responses.InternalServerResponse;
import dev.albierygs.b2bSales.exceptions.responses.NotFoundResponse;
import dev.albierygs.b2bSales.exceptions.responses.ValidationFailResponse;
import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyProfileRequestDto;
import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyProfileResponseDto;
import dev.albierygs.b2bSales.modules.company.useCases.CreateCompanyProfileUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/company")
@Tag(name = "Company")
public class CreateCompanyProfileController {

	@Autowired
	private CreateCompanyProfileUseCase createCompanyProfileUseCase;

	@PostMapping("/{id}/profile")
	@Operation(summary = "Criar um perfil para company")
	@ApiResponse(responseCode = "200", description = "Perfil criado")
	@NotFoundResponse
	@InternalServerResponse
	@ValidationFailResponse
	public ResponseEntity<CreateCompanyProfileResponseDto> create(
			@PathVariable UUID id,
			@Valid @RequestBody CreateCompanyProfileRequestDto dto
	) {
		var profile = createCompanyProfileUseCase.execute(id, dto);
		var company = profile.getCompany();

		CreateCompanyProfileResponseDto response =
				CreateCompanyProfileResponseDto.builder().companyId(profile.getCompanyId())
				                               .companyTradeName(company.getTradeName()).companyLegalName(
													   company.getLegalName()).companyCnpj(company.getCnpj()).companyRoles(company.getRoles())
				                               .companyEmail(company.getEmail()).companyLegalNature(
													   company.getLegalNature()).companyMainActivity(company.getMainActivity())
				                               .companyCreatedAt(company.getCreatedAt()).logoUrl(profile.getLogoUrl())
				                               .phone(
													   profile.getPhone()).description(profile.getDescription())
				                               .instagramUrl(profile.getInstagramUrl()).linkedinUrl(
													   profile.getLinkedinUrl()).createdAt(profile.getCreatedAt()).build();

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
}
