package br.com.thianolima.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Credito {
    private Long id;
    private Long usuarioId;
    private Long categoriaId;
    private String descricao;
    private String observacao;
    private LocalDate dataCredito;
    private BigDecimal valor;

    @Builder.Default
    private Boolean recorrente = false;
}
