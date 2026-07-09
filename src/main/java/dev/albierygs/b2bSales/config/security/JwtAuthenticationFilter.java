package dev.albierygs.b2bSales.config.security;

import dev.albierygs.b2bSales.modules.auth.UserCompanyRepository;
import dev.albierygs.b2bSales.providers.JwtProvider;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private UserCompanyRepository userCompanyRepository;

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		return PublicRoutes.ROUTES.stream()
		                          .anyMatch(route ->
													route.method().matches(request.getMethod())
															&& route.path().equals(request.getServletPath()));
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		try {

			String token = jwtProvider.getTokenFromRequest(request);

			if (token != null) {

				UUID userId = jwtProvider.getUserId(token);

				var user = userCompanyRepository.findById(userId)
				                                .orElseThrow(EntityNotFoundException::new);

				var authorities = List.of(
						new SimpleGrantedAuthority(
								"ROLE_" + user.getRole().name()
						)
				);

				UsernamePasswordAuthenticationToken authentication =
						new UsernamePasswordAuthenticationToken(
								user,
								null,
								authorities
						);

				SecurityContextHolder.getContext()
				                     .setAuthentication(authentication);
			}

		} catch (Exception ex) {
			SecurityContextHolder.clearContext();
		}

		filterChain.doFilter(request, response);
	}
}
