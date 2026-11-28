package br.com.thianolima.core.provider.database;

import br.com.thianolima.model.Credito;

import java.util.Optional;

public interface BuscarCreditoPorId {
    Optional<Credito> executar(Long creditoId, Long usuarioId);
}
