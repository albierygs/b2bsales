package dev.albierygs.b2bSales.exceptions.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.Instant;

@Builder

@Schema(description = "Response do erro")
public record ErrorResponseDTO(
		@Schema(description = "timesatmmp da requisição")
		Instant timestamp,

		@Schema(description = "status do erro")
		Integer status,

		@Schema(description = "nome do erro")
		String error,

		@Schema(description = "explicação do erro")
		String message,

		@Schema(description = "endpoint requerido", example = "/api/*")
		String path) {
}
