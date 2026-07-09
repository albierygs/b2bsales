package dev.albierygs.b2bSales.modules.auth;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserCompanyRepository extends JpaRepository<UserCompanyEntity, UUID> {

	boolean existsByEmailOrCpf(String email, String cpf);

	Optional<UserCompanyEntity> findByEmail(String email);
}
