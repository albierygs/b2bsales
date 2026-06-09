package dev.albierygs.b2bSales.modules.company.dtos;

import dev.albierygs.b2bSales.modules.company.enums.CompanyRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.company.entities.CompanyEntity}
 */
@Value
@Schema(description = "Dados para criação da Company")
public class CreateCompanyRequestDto implements Serializable {
	@Schema(description = "Razão social da Company", example = "Empresa A")
	@NotBlank(message = "tradeName obrigatório")
	String tradeName;

	@NotBlank(message = "legalName obrigatório")
	@Schema(description = "Nome fantasia da Company", example = "Empresa A")
	String legalName;

	@NotBlank(message = "cnpj obrigatório")
	@Pattern(message = "cnpj inválido", regexp = "^[0-9]{14}$")
	@Schema(description = "Cnpj da Company", example = "01234567100003")
	String cnpj;

	@NotEmpty(message = "pelo menos 1 role deve ser informada")
	@Schema(description = "Papéis da Company", examples = {"BUYER", "SELLER"})
	List<CompanyRoleEnum> roles;

	@NotBlank(message = "email obrigatório")
	@Email(message = "email inválido")
	@Schema(description = "E-mail da Company", example = "contato@example.com")
	String email;
}