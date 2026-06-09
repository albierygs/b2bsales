package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class CnpjNotFoundException extends GlobalApiException {
	public CnpjNotFoundException() {
		super("Cnpj não encontrado");
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.NOT_FOUND;
	}
}
