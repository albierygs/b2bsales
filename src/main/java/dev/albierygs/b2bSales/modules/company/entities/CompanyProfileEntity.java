package dev.albierygs.b2bSales.modules.company.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity(name = "company_profiles")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyProfileEntity {

	@Id
	private UUID companyId;

	@MapsId
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "company_id")
	@ToString.Exclude
	private CompanyEntity company;

	@URL(message = "logoUrl inválida")
	@Column(columnDefinition = "TEXT")
	private String logoUrl;

	@NotBlank(message = "phone é obrigatório")
	@Pattern(regexp = "^[0-9]{10,13}$", message = "phone inválido")
	private String phone;

	@NotBlank(message = "description obrigatória")
	@Length(min = 20, message = "description deve ter pelo menos 20 caracteres")
	@Column(columnDefinition = "TEXT")
	private String description;

	@URL(message = "instagramUrl deve ser uma URL válida")
	@Column(columnDefinition = "TEXT")
	private String instagramUrl;

	@URL(message = "linkedinUrl deve ser uma URL válida")
	@Column(columnDefinition = "TEXT")
	private String linkedinUrl;

	@CreationTimestamp(source = SourceType.DB)
	private LocalDateTime createdAt;

	@UpdateTimestamp(source = SourceType.DB)
	private LocalDateTime updatedAt;
}
