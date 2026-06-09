package dev.albierygs.b2bSales.modules.company.useCases;

import dev.albierygs.b2bSales.exceptions.custom.CnpjInfoNotMatchException;
import dev.albierygs.b2bSales.exceptions.custom.CnpjNotActiveException;
import dev.albierygs.b2bSales.exceptions.custom.CnpjNotFoundException;
import dev.albierygs.b2bSales.modules.company.dtos.CreateCompanyRequestDto;
import dev.albierygs.b2bSales.services.brasilapi.BrasilApiClient;
import dev.albierygs.b2bSales.services.brasilapi.dtos.FindCnpjResponseDTO;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VerifyCnpjCompanyUseCase {

	@Autowired
	private BrasilApiClient brasilApiClient;

	public FindCnpjResponseDTO execute(CreateCompanyRequestDto dto) {

		FindCnpjResponseDTO dataCnpj;
		try {
			dataCnpj = brasilApiClient.findCnpj(dto.getCnpj());
		} catch (FeignException.NotFound | FeignException.BadRequest e) {
			throw new CnpjNotFoundException();
		}

		if (!dataCnpj.descricao_situacao_cadastral().equalsIgnoreCase("ATIVA")) {
			throw new CnpjNotActiveException();
		}
		if (!dto.getLegalName().equalsIgnoreCase(dataCnpj.razao_social())) {
			throw new CnpjInfoNotMatchException("razão social");
		}
		if (!dto.getTradeName().equalsIgnoreCase(dataCnpj.nome_fantasia())) {
			throw new CnpjInfoNotMatchException("nome fantasia");
		}
		return dataCnpj;
	}
}
