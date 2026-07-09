package dev.albierygs.b2bSales.modules.company.entities;

import dev.albierygs.b2bSales.modules.auth.UserCompanyEntity;
import dev.albierygs.b2bSales.modules.company.enums.CompanyRoleEnum;
import dev.albierygs.b2bSales.modules.company.enums.CompanyStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.*;

@Entity(name = "companies")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@OneToOne(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
	private CompanyProfileEntity profile;

	@OneToMany(mappedBy = "company", fetch = FetchType.LAZY)
	private List<UserCompanyEntity> users = new ArrayList<>();

	@NotBlank(message = "tradeName obrigatório")
	@Column(columnDefinition = "TEXT")
	private String tradeName;

	@NotBlank(message = "legalName obrigatório")
	@Column(columnDefinition = "TEXT")
	private String legalName;

	@NotBlank(message = "cnpj obrigatório")
	@Pattern(message = "cnpj inválido", regexp = "^[0-9]{14}$")
	@Length(max = 14, min = 14, message = "cnpj deve conter exatamente 14 caracteres")
	@Column(unique = true)
	private String cnpj;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "company_roles", joinColumns = @JoinColumn(name = "company_id"))
	@Enumerated(EnumType.STRING)
	@Column(name = "role")
	private Set<CompanyRoleEnum> roles = new HashSet<>();

	@NotBlank(message = "email obrigatório")
	@Email(message = "email inválido")
	@Column(unique = true, columnDefinition = "TEXT")
	private String email;

	@NotBlank(message = "legalNature obrigatório")
	@Column(columnDefinition = "TEXT")
	private String legalNature;

	@NotBlank(message = "mainActivity obrigatório")
	@Column(columnDefinition = "TEXT")
	private String mainActivity;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CompanyStatus status = CompanyStatus.ACTIVE;

	@Column(nullable = false)
	private boolean deleted = false;

	private LocalDateTime deletedAt;

	@CreationTimestamp(source = SourceType.DB)
	private LocalDateTime createdAt;

	@UpdateTimestamp(source = SourceType.DB)
	private LocalDateTime updatedAt;
}
