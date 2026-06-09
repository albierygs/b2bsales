package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public abstract class GlobalApiException extends RuntimeException {

	public GlobalApiException(String message) {
		super(message);
	}

	public abstract HttpStatus getStatus();
}
