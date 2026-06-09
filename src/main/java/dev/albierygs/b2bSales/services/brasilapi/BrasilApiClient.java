package dev.albierygs.b2bSales.services.brasilapi;

import dev.albierygs.b2bSales.services.brasilapi.dtos.FindCnpjResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "brasil-api-client", url = "${external.brasil-api.url}")
public interface BrasilApiClient {

	@GetMapping("/cnpj/v1/{cnpj}")
	FindCnpjResponseDTO findCnpj(@PathVariable String cnpj);
}
