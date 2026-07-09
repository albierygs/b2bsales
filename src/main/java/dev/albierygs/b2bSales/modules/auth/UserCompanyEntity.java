package dev.albierygs.b2bSales.modules.auth;

import dev.albierygs.b2bSales.modules.auth.enums.UserCompanyRole;
import dev.albierygs.b2bSales.modules.company.entities.CompanyEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity(name = "user_companies")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCompanyEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "company_id", nullable = false)
	private CompanyEntity company;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String name;

	@Column(columnDefinition = "TEXT", nullable = false)
	private String hashPassword;

	@Column(unique = true, nullable = false, columnDefinition = "TEXT")
	private String email;

	@Column(length = 13, nullable = false)
	private String phone;

	@Column(unique = true, nullable = false, length = 11)
	private String cpf;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserCompanyRole role;
}
