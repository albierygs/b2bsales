package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class UserCompanyExistsException extends GlobalApiException {
	public UserCompanyExistsException() {
		super("Cpf ou email já cadastrados");
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.CONFLICT;
	}
}
