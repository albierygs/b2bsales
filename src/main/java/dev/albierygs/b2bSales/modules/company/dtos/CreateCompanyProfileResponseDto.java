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
		@Schema(description = "id da Company")
		UUID companyId, String companyTradeName,

		@Schema(description = "Nome fantasia da Company", example = "Empresa A")
		String companyLegalName,

		@Schema(description = "Cnpj da Company", example = "01234567100003")
		String companyCnpj,

		@Schema(description = "Papéis da Company", examples = {"BUYER", "SELLER"})
		Set<CompanyRoleEnum> companyRoles,

		@Schema(description = "E-mail da Company", example = "contato@example.com")
		String companyEmail,

		@Schema(description = "Razão social da Company", example = "Empresa A")
		String companyLegalNature,

		@Schema(description = "Atividade principal da Company",
				example = "Comércio varejista de artigos do vestuário e acessórios.")
		String companyMainActivity,

		@Schema(description = "Data/hora da criação da empresa")
		LocalDateTime companyCreatedAt,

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
}