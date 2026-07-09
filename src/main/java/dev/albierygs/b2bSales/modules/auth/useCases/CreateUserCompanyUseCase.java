package dev.albierygs.b2bSales.modules.auth.useCases;

import dev.albierygs.b2bSales.exceptions.custom.UserCompanyExistsException;
import dev.albierygs.b2bSales.modules.auth.UserCompanyEntity;
import dev.albierygs.b2bSales.modules.auth.UserCompanyRepository;
import dev.albierygs.b2bSales.modules.auth.dtos.CreateUserCompanyRequestDTO;
import dev.albierygs.b2bSales.modules.company.useCases.FindCompanyByIdUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateUserCompanyUseCase {

	@Autowired
	private FindCompanyByIdUseCase findCompanyByIdUseCase;

	@Autowired
	private UserCompanyRepository userCompanyRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public UserCompanyEntity execute(UUID id, CreateUserCompanyRequestDTO dto) {
		var company = findCompanyByIdUseCase.execute(id);

		if (userCompanyRepository.existsByEmailOrCpf(dto.email(), dto.cpf())) {
			throw new UserCompanyExistsException();
		}

		var userToSave = UserCompanyEntity.builder()
		                                  .phone(dto.phone())
		                                  .role(dto.role())
		                                  .name(dto.name())
		                                  .hashPassword(passwordEncoder.encode(dto.password()))
		                                  .cpf(dto.cpf())
		                                  .email(dto.email())
		                                  .company(company)
		                                  .build();

		return userCompanyRepository.save(userToSave);
	}
}
