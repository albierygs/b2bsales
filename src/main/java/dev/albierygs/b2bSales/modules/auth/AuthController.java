package dev.albierygs.b2bSales.modules.auth;

import dev.albierygs.b2bSales.exceptions.responses.*;
import dev.albierygs.b2bSales.modules.auth.dtos.CreateUserCompanyRequestDTO;
import dev.albierygs.b2bSales.modules.auth.dtos.CreateUserCompanyResponseDTO;
import dev.albierygs.b2bSales.modules.auth.dtos.LoginUserCompanyRequestDTO;
import dev.albierygs.b2bSales.modules.auth.dtos.LoginUserCompanyResponseDTO;
import dev.albierygs.b2bSales.modules.auth.useCases.CreateUserCompanyUseCase;
import dev.albierygs.b2bSales.modules.auth.useCases.LoginUserCompanyUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authorization", description = "Operações relacionas aos usuários das companies")
public class AuthController {

	@Autowired
	private LoginUserCompanyUseCase loginUserCompanyUseCase;

	@Autowired
	private CreateUserCompanyUseCase createUserCompanyUseCase;

	@PostMapping("/register")
	@PreAuthorize("hasRole('ADMIN')")
	@Operation(summary = "Cria um usuário associado a company")
	@ApiResponse(responseCode = "201", description = "Usuário criado retornado")
	@SecurityRequirement(name = "bearerAuth")
	@NotFoundResponse
	@ConflictResponse
	@InternalServerResponse
	public ResponseEntity<CreateUserCompanyResponseDTO> createUser(@RequestParam UUID companyId,
	                                                               @Valid @RequestBody
																   CreateUserCompanyRequestDTO dto) {
		var user = createUserCompanyUseCase.execute(companyId, dto);

		var response = CreateUserCompanyResponseDTO.builder()
		                                           .cpf(user.getCpf())
		                                           .name(user.getName())
		                                           .email(user.getEmail())
		                                           .phone(user.getPhone())
		                                           .id(user.getId())
		                                           .role(user.getRole())
		                                           .company(
														   CreateUserCompanyResponseDTO.Company.builder()
				                                                                               .id(user.getCompany()
				                                                                                       .getId())
				                                                                               .legalName(user
																												  .getCompany()
						                                                                                          .getLegalName())
				                                                                               .build()
												   )
		                                           .build();

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}


	@PostMapping("/login")
	@Operation(summary = "Realiza o login de um usuário")
	@ApiResponse(responseCode = "200", description = "Usuário logado")
	@ValidationFailResponse
	@UnauthorizedResponse
	@InternalServerResponse
	public ResponseEntity<LoginUserCompanyResponseDTO> login(
			@Valid @RequestBody LoginUserCompanyRequestDTO dto) {
		var response = loginUserCompanyUseCase.execute(dto.email(), dto.password());

		return ResponseEntity.ok(response);
	}
}
