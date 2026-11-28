package br.com.thianolima.entrypoint.response;

import br.com.thianolima.core.projection.CreditoPaginadoItemProjection;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreditoPaginadoItemResponse(
        Long id,
        Long categoriaId,
        String categoriaNome,
        String descricao,
        String observacao,
        LocalDate dataCredito,
        BigDecimal valor,
        Boolean recorrente
) {
    public CreditoPaginadoItemResponse(CreditoPaginadoItemProjection credito) {
        this(
                credito.getId(),
                credito.getCategoriaId(),
                credito.getCategoriaNome(),
                credito.getDescricao(),
                credito.getObservacao(),
                credito.getDataCredito(),
                credito.getValor(),
                credito.getRecorrente()
        );
    }
}
