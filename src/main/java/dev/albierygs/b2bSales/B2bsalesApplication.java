package dev.albierygs.b2bSales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class B2bsalesApplication {

	public static void main(String[] args) {
		SpringApplication.run(B2bsalesApplication.class, args);
	}

}
