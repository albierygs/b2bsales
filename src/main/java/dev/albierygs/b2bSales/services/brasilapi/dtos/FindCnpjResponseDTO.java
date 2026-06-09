package dev.albierygs.b2bSales.services.brasilapi.dtos;

public record FindCnpjResponseDTO(String natureza_juridica, String cnae_fiscal_descricao,
                                  String descricao_situacao_cadastral, String nome_fantasia, String razao_social) {
}
