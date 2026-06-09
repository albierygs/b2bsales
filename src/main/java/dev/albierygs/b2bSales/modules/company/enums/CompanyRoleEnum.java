package dev.albierygs.b2bSales.modules.company.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
@Getter
public enum CompanyRoleEnum {

	BUYER("ROLE_BUYER"),
	SELLER("ROLE_SELLER");

	private final String role;
}
