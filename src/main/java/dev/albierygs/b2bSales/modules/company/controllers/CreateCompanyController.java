package dev.albierygs.b2bSales.modules.company.controllers;

import dev.albierygs.b2bSales.exceptions.responses.BadRequestResponse;
import dev.albierygs.b2bSales.exceptions.responses.InternalServerResponse;
import dev.albierygs.b2bSales.exceptions.responses.NotFoundResponse;
import dev.albierygs.b2bSales.exceptions.responses.ValidationFailResponse;
import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyRequestDto;
import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyResponseDTO;
import dev.albierygs.b2bSales.modules.company.useCases.CreateCompanyUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company")
@Tag(name = "Company", description = "Operações relacionas as Companies")
public class CreateCompanyController {

	@Autowired
	private CreateCompanyUseCase createCompanyUseCase;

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
}
