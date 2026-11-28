package br.com.thianolima.core.usecase;

import br.com.thianolima.core.model.TipoCreditoEnum;
import br.com.thianolima.core.projection.CreditoPaginadoItemProjection;
import br.com.thianolima.core.projection.CreditoPaginadoProjection;
import br.com.thianolima.core.provider.database.BuscarCreditosPorUsuario;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

public class BuscarCreditosPorUsuarioUseCase {

    private final BuscarCreditosPorUsuario buscarCreditosPorUsuario;

    public BuscarCreditosPorUsuarioUseCase(BuscarCreditosPorUsuario buscarCreditosPorUsuario) {
        this.buscarCreditosPorUsuario = buscarCreditosPorUsuario;
    }

    public CreditoPaginadoProjection executar(
            Long usuarioId,
            YearMonth anoMes,
            Integer pagina,
            Integer tamanho,
            Long categoriaId,
            TipoCreditoEnum tipo
    ) {
        var creditos = buscarCreditosPorUsuario.executar(usuarioId, anoMes, categoriaId, tipo);
        var valorTotal = calcularValorTotal(creditos);
        var valorTotalRecorrente = calcularValorPorRecorrencia(creditos, true);
        var valorTotalAvulso = calcularValorPorRecorrencia(creditos, false);
        var totalRegistros = creditos.size();
        var totalPaginas = totalRegistros / tamanho + (totalRegistros % tamanho == 0 ? 0 : 1);
        long inicio = (long) pagina * tamanho;
        var creditosPaginados = inicio >= totalRegistros
                ? List.<CreditoPaginadoItemProjection>of()
                : creditos.subList((int) inicio, (int) Math.min(inicio + tamanho, totalRegistros));

        return CreditoPaginadoProjection.builder()
                .paginaAtual(pagina)
                .totalPaginas(totalPaginas)
                .totalRegistros(totalRegistros)
                .registrosPorPagina(tamanho)
                .valorTotal(valorTotal)
                .valorTotalRecorrente(valorTotalRecorrente)
                .valorTotalAvulso(valorTotalAvulso)
                .creditos(creditosPaginados)
                .build();
    }

    private BigDecimal calcularValorTotal(List<CreditoPaginadoItemProjection> creditos) {
        return creditos.stream()
                .map(CreditoPaginadoItemProjection::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal calcularValorPorRecorrencia(List<CreditoPaginadoItemProjection> creditos, boolean recorrente) {
        return creditos.stream()
                .filter(credito -> Boolean.valueOf(recorrente).equals(credito.getRecorrente()))
                .map(CreditoPaginadoItemProjection::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
