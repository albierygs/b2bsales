package dev.albierygs.b2bSales.modules.auth.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for {@link dev.albierygs.b2bSales.modules.auth.UserCompanyEntity}
 */
@Schema(description = "Dados do login")
@Builder
public record LoginUserCompanyResponseDTO(
		@Schema(description = "ID do user")
		UUID userId,

		@Schema(description = "token jwt gerado")
		String token,

		@Schema(description = "Instant de expiração")
		Instant expiration
)
		implements Serializable {
}