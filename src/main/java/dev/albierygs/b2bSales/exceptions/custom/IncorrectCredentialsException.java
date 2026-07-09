package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class IncorrectCredentialsException extends GlobalApiException {
	public IncorrectCredentialsException() {
		super("email/senha incorreto");
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.UNAUTHORIZED;
	}
}
