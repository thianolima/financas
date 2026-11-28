package br.com.thianolima.entrypoint.response;

import br.com.thianolima.core.projection.CreditoPaginadoProjection;

import java.math.BigDecimal;
import java.util.List;

public record CreditoPaginadoResponse(
        Integer paginaAtual,
        Integer totalPaginas,
        Integer totalRegistros,
        Integer registrosPorPagina,
        BigDecimal valorTotal,
        BigDecimal valorTotalRecorrente,
        BigDecimal valorTotalAvulso,
        List<CreditoPaginadoItemResponse> creditos
) {
    public CreditoPaginadoResponse(CreditoPaginadoProjection creditos) {
        this(
                creditos.getPaginaAtual(),
                creditos.getTotalPaginas(),
                creditos.getTotalRegistros(),
                creditos.getRegistrosPorPagina(),
                creditos.getValorTotal(),
                creditos.getValorTotalRecorrente(),
                creditos.getValorTotalAvulso(),
                creditos.getCreditos().stream().map(CreditoPaginadoItemResponse::new).toList()
        );
    }
}
