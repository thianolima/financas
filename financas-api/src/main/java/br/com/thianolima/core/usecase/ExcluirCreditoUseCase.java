package br.com.thianolima.core.usecase;

import br.com.thianolima.core.provider.database.BuscarCreditoPorId;
import br.com.thianolima.core.provider.database.ExcluirCredito;

public class ExcluirCreditoUseCase {

    private final ExcluirCredito excluirCredito;
    private final BuscarCreditoPorId buscarCreditoPorId;

    public ExcluirCreditoUseCase(
            ExcluirCredito excluirCredito,
            BuscarCreditoPorId buscarCreditoPorId
    ) {
        this.excluirCredito = excluirCredito;
        this.buscarCreditoPorId = buscarCreditoPorId;
    }

    public void executar(Long creditoId, Long usuarioId) {
        buscarCreditoPorId.executar(creditoId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Crédito não encontrado"));

        excluirCredito.executar(creditoId, usuarioId);
    }
}
