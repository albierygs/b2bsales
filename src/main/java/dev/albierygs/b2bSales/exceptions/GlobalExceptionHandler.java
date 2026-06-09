package dev.albierygs.b2bSales.exceptions;

import dev.albierygs.b2bSales.exceptions.custom.GlobalApiException;
import dev.albierygs.b2bSales.exceptions.dtos.ErrorResponseDTO;
import dev.albierygs.b2bSales.exceptions.dtos.ValidationErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(GlobalApiException.class)
	public ResponseEntity<ErrorResponseDTO> handleApiException(
			GlobalApiException ex,
			HttpServletRequest request
	) {

		ErrorResponseDTO response =
				new ErrorResponseDTO(
						Instant.now(),
						ex.getStatus().value(),
						ex.getStatus().getReasonPhrase(),
						ex.getMessage(),
						request.getRequestURI()
				);

		return ResponseEntity
				.status(ex.getStatus())
				.body(response);
	}


	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationErrorResponseDTO> handleArgumentException(
			MethodArgumentNotValidException ex,
			HttpServletRequest request
	) {
		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult()
		  .getFieldErrors()
		  .forEach(error ->
						   errors.put(
								   error.getField(),
						           error.getDefaultMessage()
						   )
		  );

		var responseStatus = HttpStatus.UNPROCESSABLE_CONTENT;

		ValidationErrorResponseDTO response =
				new ValidationErrorResponseDTO(
						Instant.now(),
						responseStatus.value(),
						responseStatus.getReasonPhrase(),
						"Falha na validação dos dados",
						request.getRequestURI(),
						errors
				);

		return ResponseEntity
				.badRequest()
				.body(response);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ValidationErrorResponseDTO> handleJsonParse(
			HttpMessageNotReadableException ex,
			HttpServletRequest request
	) {
		Throwable cause = ex.getCause();

		if (cause instanceof InvalidFormatException invalid
				&& invalid.getTargetType().isEnum()) {

			String field =
					invalid.getPath().getFirst().getPropertyName();

			String value =
					String.valueOf(invalid.getValue());

			Map<String, String> errors = new HashMap<>();

			errors.put(
					field, String.format(
							"Valor '%s' inválido",
							value
					)
			);

			return ResponseEntity.badRequest()
			                     .body(
										 new ValidationErrorResponseDTO(
												 Instant.now(),
							                     422,
							                     "Bad Request",
							                     "Falha na validação dos dados",
							                     request.getRequestURI(),
							                     errors

										 ));
		}

		throw ex;
	}
}
