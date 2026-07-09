package dev.albierygs.b2bSales.modules.auth.dtos;

import dev.albierygs.b2bSales.modules.auth.enums.UserCompanyRole;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.auth.UserCompanyEntity}
 */
@Schema(description = "Dados para criar um user vincualdo a company")
public record CreateUserCompanyRequestDTO(
		@Schema(description = "nome do user")
		@Pattern(message = "informe nome e sobrenome", regexp = "^[A-Za-zÀ-ÿ]{2,}(?:\\s+[A-Za-zÀ-ÿ]{2,})+$")
		@NotBlank(message = "name obrigatório")
		String name,

		@NotBlank(message = "password obrigatória")
		@Length(message = "password deve conter ao menos 6 caracteres", min = 6)
		@Schema(description = "senha do user, no mínimo 6 caracteres", example = "abc123", minLength = 6)
		String password,

		@Email(message = "email inválido")
		@NotBlank(message = "email obrigatório")
		@Schema(description = "email do user")
		String email,

		@NotBlank(message = "phone obrigatório")
		@Length(message = "phone deve ter entre 10 e 13 caracteres", min = 10, max = 13)
		@Schema(description = "telefone do user, com DDD", minLength = 10, maxLength = 13)
		String phone,

		@Pattern(message = "cpf inválido", regexp = "^\\d{11}$")
		@NotBlank(message = "cpf obrigatório")
		@Schema(description = "cpf do user, somente números", example = "1234568901", minLength = 11, maxLength = 11)
		String cpf,

		@NotNull(message = "role obrigatório")
		@Schema(description = "role do user", examples = {"ADMIN", "SELLER"})
		UserCompanyRole role
)
		implements Serializable {
}