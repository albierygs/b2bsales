package dev.albierygs.b2bSales.config.security;

import org.springframework.http.HttpMethod;

import java.util.List;

public class PublicRoutes {

	public static final List<PublicRoute> ROUTES = List.of(
			new PublicRoute(HttpMethod.POST, "/swagger-ui/**"),
			new PublicRoute(HttpMethod.GET, "/v3/api-docs/**"),
			new PublicRoute(HttpMethod.GET, "/swagger-ui.html"),
			new PublicRoute(HttpMethod.GET, "/docs/**"),
			new PublicRoute(HttpMethod.POST, "/api/auth/login"),
			new PublicRoute(HttpMethod.POST, "/api/companies")
	);


	public record PublicRoute(HttpMethod method, String path) {
	}
}
