package dev.albierygs.b2bSales.modules.company.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.URL;

import java.io.Serializable;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.company.entities.CompanyProfileEntity}
 */
@Schema(description = "Dados para criação do perfil da company")
public record CreateCompanyProfileRequestDto(
		@Schema(description = "url da logo da empresa", example = "https://local-da-imagem.com")
		@URL(message = "logoUrl inválida")
		String logoUrl,

		@Schema(description = "telefone da empresa", example = "1140001000")
		@Pattern(message = "phone inválido", regexp = "^[0-9]{10,13}$")
		@NotBlank(message = "phone obrigatório")
		String phone,

		@Schema(description = "descrição da empresa")
		@NotBlank(message = "description obrigatória")
		@Length(message = "description deve ter pelo menos 20 caracteres", min = 20)
		String description,

		@Schema(description = "url do perfil do instgaram da empresa", example = "https://instagram.com/...")
		@URL(message = "instagramUrl inválida")
		String instagramUrl,

		@Schema(description = "url do perfil do linkedin da empresa", example = "https://linkedin.com/in/...")
		@URL(message = "linkedinUrl inválida")
		String linkedinUrl
)
		implements Serializable {
}