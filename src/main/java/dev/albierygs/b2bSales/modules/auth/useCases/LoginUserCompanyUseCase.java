package dev.albierygs.b2bSales.modules.auth.useCases;

import dev.albierygs.b2bSales.exceptions.custom.IncorrectCredentialsException;
import dev.albierygs.b2bSales.modules.auth.UserCompanyRepository;
import dev.albierygs.b2bSales.modules.auth.dtos.LoginUserCompanyResponseDTO;
import dev.albierygs.b2bSales.providers.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginUserCompanyUseCase {

	@Autowired
	private UserCompanyRepository userCompanyRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtProvider jwtProvider;

	public LoginUserCompanyResponseDTO execute(String email, String password) {
		var user = userCompanyRepository
				.findByEmail(email)
				.orElseThrow(IncorrectCredentialsException::new);

		if (!passwordEncoder.matches(password, user.getHashPassword())) {
			throw new IncorrectCredentialsException();
		}

		var token = jwtProvider.generateToken(user);

		return LoginUserCompanyResponseDTO.builder()
		                                  .userId(user.getId())
		                                  .token(token)
		                                  .expiration(jwtProvider.getExpiration(token))
		                                  .build();
	}
}
