package dev.albierygs.b2bSales.modules.company.dtos;

import dev.albierygs.b2bSales.modules.company.enums.CompanyRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;


/**
 * DTO for {@link dev.albierygs.b2bSales.modules.company.entities.CompanyEntity}
 */
@Builder
@Schema(description = "Dados de resposta da criação da Company")
public record CreateCompanyResponseDTO(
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

		@Schema(description = "Natureza Jurídica da Company", example = "Microempreendedor Individual")
		String legalNature,

		@Schema(description = "Atividade principal da Company",
				example = "Comércio varejista de artigos do vestuário e acessórios.")
		String mainActivity,

		@Schema(description = "Data/hora da criação")
		LocalDateTime createdAt)
		implements Serializable {
}