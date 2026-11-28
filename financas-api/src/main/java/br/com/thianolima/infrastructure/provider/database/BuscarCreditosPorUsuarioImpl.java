package br.com.thianolima.infrastructure.provider.database;

import br.com.thianolima.core.model.TipoCreditoEnum;
import br.com.thianolima.core.projection.CreditoPaginadoItemProjection;
import br.com.thianolima.core.provider.database.BuscarCreditosPorUsuario;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;

@Service
public class BuscarCreditosPorUsuarioImpl implements BuscarCreditosPorUsuario {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public BuscarCreditosPorUsuarioImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CreditoPaginadoItemProjection> executar(
            Long usuarioId,
            YearMonth anoMes,
            Long categoriaId,
            TipoCreditoEnum tipo
    ) {
        var sql = new StringBuilder(
                """
                    SELECT c.credito_id,
                           c.categoria_id,
                           cat.nome AS categoria_nome,
                           c.descricao,
                           c.observacao,
                           c.data_credito,
                           c.valor,
                           c.recorrente
                    FROM tb_creditos c
                    LEFT JOIN tb_categorias cat ON cat.categoria_id = c.categoria_id
                    WHERE c.usuario_id = :usuarioId
                    AND EXTRACT(YEAR FROM c.data_credito) = :ano
                    AND EXTRACT(MONTH FROM c.data_credito) = :mes
                """
        );

        var params = new MapSqlParameterSource()
                .addValue("usuarioId", usuarioId)
                .addValue("ano", anoMes.getYear())
                .addValue("mes", anoMes.getMonthValue());

        if (categoriaId != null) {
            sql.append(" AND c.categoria_id = :categoriaId");
            params.addValue("categoriaId", categoriaId);
        }
        if (tipo != null) {
            switch (tipo) {
                case RECORRENTE -> sql.append(" AND c.recorrente = true");
                case AVULSO -> sql.append(" AND c.recorrente = false");
            }
        }
        sql.append(" ORDER BY c.data_credito DESC, c.credito_id DESC");

        return jdbcTemplate.query(sql.toString(), params, (rs, rowNum) ->
                CreditoPaginadoItemProjection.builder()
                        .id(rs.getLong("credito_id"))
                        .categoriaId(rs.getObject("categoria_id", Long.class))
                        .categoriaNome(rs.getString("categoria_nome"))
                        .descricao(rs.getString("descricao"))
                        .observacao(rs.getString("observacao"))
                        .dataCredito(rs.getDate("data_credito").toLocalDate())
                        .valor(rs.getBigDecimal("valor"))
                        .recorrente(rs.getBoolean("recorrente"))
                        .build()
        );
    }
}
