package br.com.thianolima.core.usecase;

import br.com.thianolima.core.provider.database.BuscarCategoriaPorId;
import br.com.thianolima.core.provider.database.BuscarCreditoPorId;
import br.com.thianolima.core.provider.database.SalvarCredito;
import br.com.thianolima.model.Credito;

public class AlterarCreditoUseCase {

    private final SalvarCredito salvarCredito;
    private final BuscarCreditoPorId buscarCreditoPorId;
    private final BuscarCategoriaPorId buscarCategoriaPorId;

    public AlterarCreditoUseCase(
            SalvarCredito salvarCredito,
            BuscarCreditoPorId buscarCreditoPorId,
            BuscarCategoriaPorId buscarCategoriaPorId
    ) {
        this.salvarCredito = salvarCredito;
        this.buscarCreditoPorId = buscarCreditoPorId;
        this.buscarCategoriaPorId = buscarCategoriaPorId;
    }

    public void executar(Credito credito) {
        existeCredito(credito.getId(), credito.getUsuarioId());
        existeCategoria(credito.getCategoriaId(), credito.getUsuarioId());
        salvarCredito.executar(credito);
    }

    private void existeCredito(Long creditoId, Long usuarioId) {
        buscarCreditoPorId.executar(creditoId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Crédito não encontrado"));
    }

    private void existeCategoria(Long categoriaId, Long usuarioId) {
        if (categoriaId == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        buscarCategoriaPorId.executar(categoriaId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

}
