package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class CnpjNotActiveException extends GlobalApiException {
	public CnpjNotActiveException() {
		super("cnpj não está ativo");
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.BAD_REQUEST;
	}
}
