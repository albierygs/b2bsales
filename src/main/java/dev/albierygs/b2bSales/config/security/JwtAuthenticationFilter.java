package dev.albierygs.b2bSales.config.security;

import dev.albierygs.b2bSales.modules.company.repositories.CompanyRepository;
import dev.albierygs.b2bSales.providers.JwtProvider;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private CompanyRepository companyRepository;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		var jwtToken = jwtProvider.getTokenFromRequest(request);

		try {
			if (jwtToken != null) {

			}
		} catch (Exception e) {
			throw new ServletException("Invalid JWT token", e);
		}

		filterChain.doFilter(request, response);
	}
}
