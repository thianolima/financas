package br.com.thianolima.core.provider.database;

import br.com.thianolima.core.model.TipoCreditoEnum;
import br.com.thianolima.core.projection.CreditoPaginadoItemProjection;

import java.time.YearMonth;
import java.util.List;

public interface BuscarCreditosPorUsuario {
    List<CreditoPaginadoItemProjection> executar(
            Long usuarioId,
            YearMonth anoMes,
            Long categoriaId,
            TipoCreditoEnum tipo
    );
}
