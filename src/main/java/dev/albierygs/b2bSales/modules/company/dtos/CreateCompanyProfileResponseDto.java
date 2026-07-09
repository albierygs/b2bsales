package dev.albierygs.b2bSales.modules.company.dtos;

import dev.albierygs.b2bSales.modules.company.enums.CompanyRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.company.entities.CompanyProfileEntity}
 */
@Builder
@Schema(description = "Dados de resposta da criação do perfil da empresa")
public record CreateCompanyProfileResponseDto(
		Company company,

		@Schema(description = "url da logo da empresa", example = "https://local-da-imagem.com")
		String logoUrl,

		@Schema(description = "telefone da empresa", example = "1140001000")
		String phone,

		@Schema(description = "descrição da empresa")
		String description,

		@Schema(description = "url do perfil do instgaram da empresa", example = "https://instagram.com/...")
		String instagramUrl,

		@Schema(description = "url do perfil do linkedin da empresa", example = "https://linkedin.com/in/...")
		String linkedinUrl,

		@Schema(description = "Data/hora da criação do perfil da empresa")
		LocalDateTime createdAt
)
		implements Serializable {

	@Builder
	@Schema(description = "Dados da company")
	public record Company(
			@Schema(description = "id da Company")
			UUID id,

			@Schema(description = "Razão social da Company", example = "Empresa A")
			String tradeName,

			@Schema(description = "Nome fantasia da Company", example = "Empresa A")
			String legalName,

			@Schema(description = "Cnpj da Company", example = "01234567100003")
			String cnpj,

			@Schema(description = "Papéis da Company", examples = {"BUYER", "SELLER"})
			Set<CompanyRoleEnum> roles,

			@Schema(description = "E-mail da Company", example = "contato@example.com")
			String email,

			@Schema(description = "Razão social da Company", example = "Empresa A")
			String legalNature,

			@Schema(description = "Atividade principal da Company",
					example = "Comércio varejista de artigos do vestuário e acessórios.")
			String mainActivity,

			@Schema(description = "Data/hora da criação da empresa")
			LocalDateTime createdAt
	) {
	}
}