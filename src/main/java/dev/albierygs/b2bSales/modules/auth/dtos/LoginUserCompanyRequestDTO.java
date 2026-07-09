package dev.albierygs.b2bSales.modules.auth.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.auth.UserCompanyEntity}
 */
@Schema(description = "Dados para logar com um user vincualdo a company")
public record LoginUserCompanyRequestDTO(
		@NotBlank(message = "password obrigatória")
		@Schema(description = "senha do user", example = "abc123")
		String password,

		@Email(message = "email inválido")
		@NotBlank(message = "email obrigatório")
		@Schema(description = "email do user")
		String email
)
		implements Serializable {
}