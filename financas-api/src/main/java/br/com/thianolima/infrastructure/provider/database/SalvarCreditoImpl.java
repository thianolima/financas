package br.com.thianolima.infrastructure.provider.database;

import br.com.thianolima.core.provider.database.SalvarCredito;
import br.com.thianolima.infrastructure.provider.database.entity.CreditoEntity;
import br.com.thianolima.model.Credito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalvarCreditoImpl implements SalvarCredito {

    @PersistenceContext
    private final EntityManager entityManager;

    public SalvarCreditoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Transactional
    @Override
    public Credito executar(Credito credito) {
        var novoCredito = new CreditoEntity(credito);
        var creditoSalvo = entityManager.merge(novoCredito);
        return creditoSalvo.toModel();
    }
}
