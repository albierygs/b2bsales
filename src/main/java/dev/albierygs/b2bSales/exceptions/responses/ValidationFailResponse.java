package dev.albierygs.b2bSales.exceptions.responses;

import dev.albierygs.b2bSales.exceptions.dtos.ValidationErrorResponseDTO;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@ApiResponse(
		responseCode = "422",
		description = "Unprocessable content",
		content = @Content(
				schema = @Schema(implementation = ValidationErrorResponseDTO.class)
		)
)
public @interface ValidationFailResponse {
}
