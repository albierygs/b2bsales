package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class EntityNotFoundException extends GlobalApiException {
	public EntityNotFoundException(String message) {
		super(message);
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.NOT_FOUND;
	}
}
