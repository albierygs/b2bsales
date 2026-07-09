package dev.albierygs.b2bSales.modules.auth.dtos;

import dev.albierygs.b2bSales.modules.auth.enums.UserCompanyRole;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.UUID;

@Builder
@Schema(description = "Dados do user criado")
public record CreateUserCompanyResponseDTO(
		@Schema(description = "ID do user")
		UUID id,

		@Schema(description = "nome do user")
		String name,

		Company company,

		@Schema(description = "email do user")
		String email,

		@Schema(description = "telefone do user, com DDD")
		String phone,

		@Schema(description = "cpf do user, somente números", example = "1234568901")
		String cpf,

		@Schema(description = "role do user", examples = {"ADMIN", "SELLER"})
		UserCompanyRole role
) {

	@Builder
	@Schema(description = "Dados da company")
	public record Company(
			@Schema(description = "id da Company")
			UUID id,

			@Schema(description = "Nome fantasia da Company", example = "Empresa A")
			String legalName
	) {
	}
}
