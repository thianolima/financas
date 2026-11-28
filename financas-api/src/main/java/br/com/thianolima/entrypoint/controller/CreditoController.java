package br.com.thianolima.entrypoint.controller;

import br.com.thianolima.core.model.TipoCreditoEnum;
import br.com.thianolima.core.usecase.AlterarCreditoUseCase;
import br.com.thianolima.core.usecase.BuscarCreditosPorUsuarioUseCase;
import br.com.thianolima.core.usecase.ExcluirCreditoUseCase;
import br.com.thianolima.core.usecase.InserirCreditoUseCase;
import br.com.thianolima.entrypoint.request.CreditoRequest;
import br.com.thianolima.entrypoint.response.CreditoPaginadoResponse;
import io.micrometer.tracing.ScopedSpan;
import io.micrometer.tracing.Tracer;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;

@Slf4j
@RestController
@RequestMapping("/creditos")
public class CreditoController {

    private final Tracer tracer;
    private final AlterarCreditoUseCase alterarCreditoUseCase;
    private final InserirCreditoUseCase inserirCreditoUseCase;
    private final ExcluirCreditoUseCase excluirCreditoUseCase;
    private final BuscarCreditosPorUsuarioUseCase buscarCreditosPorUsuarioUseCase;

    public CreditoController(
            Tracer tracer,
            AlterarCreditoUseCase alterarCreditoUseCase,
            InserirCreditoUseCase inserirCreditoUseCase,
            ExcluirCreditoUseCase excluirCreditoUseCase,
            BuscarCreditosPorUsuarioUseCase buscarCreditosPorUsuarioUseCase
    ) {
        this.tracer = tracer;
        this.alterarCreditoUseCase = alterarCreditoUseCase;
        this.inserirCreditoUseCase = inserirCreditoUseCase;
        this.excluirCreditoUseCase = excluirCreditoUseCase;
        this.buscarCreditosPorUsuarioUseCase = buscarCreditosPorUsuarioUseCase;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'BASICO')")
    public ResponseEntity<CreditoPaginadoResponse> listar(
            JwtAuthenticationToken token,
            @RequestParam(value = "anomes") @DateTimeFormat(pattern = "yyyyMM") YearMonth anoMes,
            @RequestParam(value = "pagina", defaultValue = "0")
            @Min(value = 0, message = "Página deve ser maior ou igual a zero") int pagina,
            @RequestParam(value = "tamanho", defaultValue = "20")
            @Min(value = 1, message = "Tamanho deve ser maior que zero") int tamanho,
            @RequestParam(value = "categoria", required = false) Long categoriaId,
            @RequestParam(value = "tipo", required = false) TipoCreditoEnum tipo
    ) {
        ScopedSpan span = tracer.startScopedSpan("creditos-listar");
        try {
            var usuarioId = extrairUsuarioIdDoToken(token);
            var resultado = buscarCreditosPorUsuarioUseCase.executar(
                    usuarioId, anoMes, pagina, tamanho, categoriaId, tipo
            );
            return ResponseEntity.ok(new CreditoPaginadoResponse(resultado));
        } catch (Exception exception) {
            log.error("Erro: {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            span.end();
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'BASICO')")
    public ResponseEntity<?> inserir(
            @RequestBody @Valid CreditoRequest request,
            JwtAuthenticationToken token
    ) {
        ScopedSpan span = tracer.startScopedSpan("creditos-inserir");
        try {
            var usuarioId = extrairUsuarioIdDoToken(token);
            var credito = request.toModel();
            credito.setUsuarioId(usuarioId);
            inserirCreditoUseCase.executar(credito);
            return ResponseEntity.ok().build();
        } catch (Exception exception) {
            log.error("Erro: {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            span.end();
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'BASICO')")
    public ResponseEntity<?> alterar(
            @PathVariable(value = "id") Long creditoId,
            @RequestBody @Valid CreditoRequest request,
            JwtAuthenticationToken token
    ) {
        ScopedSpan span = tracer.startScopedSpan("creditos-alterar");
        try {
            var usuarioId = extrairUsuarioIdDoToken(token);
            var credito = request.toModel();
            credito.setUsuarioId(usuarioId);
            credito.setId(creditoId);
            alterarCreditoUseCase.executar(credito);
            return ResponseEntity.ok().build();
        } catch (Exception exception) {
            log.error("Erro: {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            span.end();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'BASICO')")
    public ResponseEntity<?> excluir(
            @PathVariable(value = "id") Long creditoId,
            JwtAuthenticationToken token
    ) {
        ScopedSpan span = tracer.startScopedSpan("creditos-excluir");
        try {
            var usuarioId = extrairUsuarioIdDoToken(token);
            excluirCreditoUseCase.executar(creditoId, usuarioId);
            return ResponseEntity.ok().build();
        } catch (Exception exception) {
            log.error("Erro: {}", exception.getMessage());
            throw new RuntimeException(exception);
        } finally {
            span.end();
        }
    }

    private Long extrairUsuarioIdDoToken(JwtAuthenticationToken token) {
        return Long.parseLong(token.getTokenAttributes().get("sub").toString());
    }
}
