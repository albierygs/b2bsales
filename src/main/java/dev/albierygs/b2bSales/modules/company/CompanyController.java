package dev.albierygs.b2bSales.modules.company;

import dev.albierygs.b2bSales.exceptions.responses.BadRequestResponse;
import dev.albierygs.b2bSales.exceptions.responses.InternalServerResponse;
import dev.albierygs.b2bSales.exceptions.responses.NotFoundResponse;
import dev.albierygs.b2bSales.exceptions.responses.ValidationFailResponse;
import dev.albierygs.b2bSales.modules.company.dtos.*;
import dev.albierygs.b2bSales.modules.company.useCases.CreateCompanyProfileUseCase;
import dev.albierygs.b2bSales.modules.company.useCases.CreateCompanyUseCase;
import dev.albierygs.b2bSales.modules.company.useCases.FindCompanyByIdUseCase;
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
@RequestMapping("/api/companies")
@Tag(name = "Company", description = "Operações relacionas as Companies")
public class CompanyController {

	@Autowired
	private CreateCompanyUseCase createCompanyUseCase;

	@Autowired
	private CreateCompanyProfileUseCase createCompanyProfileUseCase;

	@Autowired
	private FindCompanyByIdUseCase findCompanyByIdUseCase;

	@PostMapping("/")
	@Operation(summary = "Criar uma company")
	@ApiResponse(responseCode = "200", description = "Company criada")
	@NotFoundResponse
	@InternalServerResponse
	@BadRequestResponse
	@ValidationFailResponse
	public ResponseEntity<CreateCompanyResponseDTO> create(@Valid @RequestBody CreateCompanyRequestDto requestDto) {
		var company = createCompanyUseCase.execute(requestDto);

		var companyForResponse = CreateCompanyResponseDTO.builder()
		                                                 .id(company.getId())
		                                                 .tradeName(company.getTradeName())
		                                                 .legalName(company.getLegalName())
		                                                 .cnpj(company.getCnpj())
		                                                 .roles(company.getRoles())
		                                                 .email(company.getEmail())
		                                                 .legalNature(company.getLegalNature())
		                                                 .mainActivity(company.getMainActivity())
		                                                 .createdAt(company.getCreatedAt())
		                                                 .build();

		return ResponseEntity.ok(companyForResponse);
	}


	@PostMapping("/{id}/profile")
	@Operation(summary = "Cria ou atualiza um perfil para company")
	@ApiResponse(responseCode = "200", description = "Perfil criado/atualizado")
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
				CreateCompanyProfileResponseDto.builder()
				                               .logoUrl(profile.getLogoUrl())
				                               .phone(profile.getPhone())
				                               .description(profile.getDescription())
				                               .instagramUrl(profile.getInstagramUrl())
				                               .linkedinUrl(profile.getLinkedinUrl())
				                               .createdAt(profile.getCreatedAt())
				                               .company(
													   CreateCompanyProfileResponseDto.Company.builder()
						                                                                      .id(company.getId())
						                                                                      .email(company.getEmail())
						                                                                      .roles(company.getRoles())
						                                                                      .mainActivity(
																									  company.getMainActivity())
						                                                                      .tradeName(
																									  company.getTradeName())
						                                                                      .legalName(
																									  company.getLegalName())
						                                                                      .cnpj(company.getCnpj())
						                                                                      .legalNature(
																									  company.getLegalNature())
						                                                                      .createdAt(
																									  company.getCreatedAt())
						                                                                      .build()
											   )
				                               .build();

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}


	@GetMapping("/{id}")
	@Operation(summary = "Recupera uma company")
	@ApiResponse(responseCode = "200", description = "Company retornada")
	@NotFoundResponse
	@InternalServerResponse
	public ResponseEntity<GetCompanyResponseDTO> find(@PathVariable UUID id) {
		var company = findCompanyByIdUseCase.execute(id);
		var profile = company.getProfile();

		var response = GetCompanyResponseDTO.builder()
		                                    .id(company.getId())
		                                    .mainActivity(company.getMainActivity())
		                                    .createdAt(company.getCreatedAt())
		                                    .cnpj(company.getCnpj())
		                                    .email(company.getEmail())
		                                    .roles(company.getRoles())
		                                    .legalName(company.getLegalName())
		                                    .legalNature(company.getLegalNature())
		                                    .tradeName(company.getTradeName())
		                                    .profile(
													GetCompanyResponseDTO.Profile.builder()
				                                                                 .phone(profile.getPhone())
				                                                                 .linkedinUrl(profile.getLinkedinUrl())
				                                                                 .logoUrl(profile.getLogoUrl())
				                                                                 .instagramUrl(
																						 profile.getInstagramUrl())
				                                                                 .description(profile.getDescription())
				                                                                 .createdAt(profile.getCreatedAt())

				                                                                 .build()
											)
		                                    .build();

		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
