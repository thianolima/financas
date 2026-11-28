package br.com.thianolima.infrastructure.provider.database.entity;

import br.com.thianolima.model.Credito;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_creditos")
@Builder
public class CreditoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "credito_id")
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "categoria_id")
    private Long categoriaId;

    @Column(name = "descricao", nullable = false, length = 255)
    private String descricao;

    @Column(name = "observacao", length = 255)
    private String observacao;

    @Column(name = "data_credito", nullable = false)
    private LocalDate dataCredito;

    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @Builder.Default
    @Column(name = "recorrente", nullable = false)
    private Boolean recorrente = false;

    public CreditoEntity(Credito credito) {
        this.id = credito.getId();
        this.usuarioId = credito.getUsuarioId();
        this.categoriaId = credito.getCategoriaId();
        this.descricao = credito.getDescricao();
        this.observacao = credito.getObservacao();
        this.dataCredito = credito.getDataCredito();
        this.valor = credito.getValor();
        this.recorrente = credito.getRecorrente();
    }

    public Credito toModel() {
        return Credito.builder()
                .id(id)
                .usuarioId(usuarioId)
                .categoriaId(categoriaId)
                .descricao(descricao)
                .observacao(observacao)
                .dataCredito(dataCredito)
                .valor(valor)
                .recorrente(recorrente)
                .build();
    }
}
