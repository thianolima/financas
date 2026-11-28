package br.com.thianolima.core.usecase;

import br.com.thianolima.core.provider.database.BuscarCategoriaPorId;
import br.com.thianolima.core.provider.database.SalvarCredito;
import br.com.thianolima.model.Credito;

public class InserirCreditoUseCase {

    private final SalvarCredito salvarCredito;
    private final BuscarCategoriaPorId buscarCategoriaPorId;

    public InserirCreditoUseCase(
            SalvarCredito salvarCredito,
            BuscarCategoriaPorId buscarCategoriaPorId
    ) {
        this.salvarCredito = salvarCredito;
        this.buscarCategoriaPorId = buscarCategoriaPorId;
    }

    public void executar(Credito credito) {
        existeCategoria(credito.getCategoriaId(), credito.getUsuarioId());
        salvarCredito.executar(credito);
    }

    private void existeCategoria(Long categoriaId, Long usuarioId) {
        if (categoriaId == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        buscarCategoriaPorId.executar(categoriaId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }
}
