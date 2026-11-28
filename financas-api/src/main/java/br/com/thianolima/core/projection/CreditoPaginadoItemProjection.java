package br.com.thianolima.core.projection;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreditoPaginadoItemProjection {
    private Long id;
    private Long categoriaId;
    private String categoriaNome;
    private String descricao;
    private String observacao;
    private LocalDate dataCredito;
    private BigDecimal valor;
    private Boolean recorrente;
}
