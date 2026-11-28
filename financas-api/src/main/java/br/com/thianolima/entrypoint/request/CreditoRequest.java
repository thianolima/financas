package br.com.thianolima.entrypoint.request;

import br.com.thianolima.model.Credito;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreditoRequest(
        @NotNull
        Long categoriaId,

        @NotBlank
        @Size(max = 255)
        String descricao,

        @Size(max = 255)
        String observacao,

        @NotNull LocalDate
        dataCredito,

        @NotNull
        @Digits(integer = 13, fraction = 2)
        BigDecimal valor,

        @NotNull
        Boolean recorrente
) {
    public Credito toModel() {
        return Credito.builder()
                .categoriaId(categoriaId)
                .descricao(descricao)
                .observacao(observacao)
                .dataCredito(dataCredito)
                .valor(valor)
                .recorrente(recorrente)
                .build();
    }
}
