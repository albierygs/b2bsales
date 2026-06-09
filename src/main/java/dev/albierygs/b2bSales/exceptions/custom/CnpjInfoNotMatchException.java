package dev.albierygs.b2bSales.exceptions.custom;

import org.springframework.http.HttpStatus;

public class CnpjInfoNotMatchException extends GlobalApiException {
	public CnpjInfoNotMatchException(String field) {
		super(field + " informado não corresponde ao CNPJ");
	}

	@Override
	public HttpStatus getStatus() {
		return HttpStatus.BAD_REQUEST;
	}
}
