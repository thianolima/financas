package br.com.thianolima.infrastructure.provider.database;

import br.com.thianolima.core.provider.database.BuscarCreditoPorId;
import br.com.thianolima.infrastructure.provider.database.entity.CreditoEntity;
import br.com.thianolima.model.Credito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarCreditoPorIdImpl implements BuscarCreditoPorId {

    @PersistenceContext
    private final EntityManager entityManager;

    public BuscarCreditoPorIdImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Optional<Credito> executar(Long creditoId, Long usuarioId) {
        var consulta =
                """
                    SELECT c FROM CreditoEntity c
                    WHERE c.usuarioId = :usuarioId AND c.id = :creditoId
                """;

        return entityManager.createQuery(consulta, CreditoEntity.class)
                .setParameter("usuarioId", usuarioId)
                .setParameter("creditoId", creditoId)
                .getResultList()
                .stream()
                .map(CreditoEntity::toModel)
                .findFirst();
    }
}
