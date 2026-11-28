package br.com.thianolima.infrastructure.provider.database;

import br.com.thianolima.core.provider.database.ExcluirCredito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ExcluirCreditoImpl implements ExcluirCredito {

    @PersistenceContext
    private final EntityManager entityManager;

    public ExcluirCreditoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Transactional
    @Override
    public void executar(Long creditoId, Long usuarioId) {
        var consulta = """
                DELETE FROM CreditoEntity c
                WHERE c.id = :creditoId AND c.usuarioId = :usuarioId
                """;

        var excluidos = entityManager.createQuery(consulta)
                .setParameter("creditoId", creditoId)
                .setParameter("usuarioId", usuarioId)
                .executeUpdate();

        if (excluidos == 0) {
            throw new RuntimeException("Crédito não encontrado");
        }
    }
}
