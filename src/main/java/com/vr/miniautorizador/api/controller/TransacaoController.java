package com.vr.miniautorizador.api.controller;

import com.vr.miniautorizador.api.dto.TransacaoRequest;
import com.vr.miniautorizador.application.usecases.AutorizarTransacaoUseCase;
import com.vr.miniautorizador.domain.exceptions.CartaoInexistenteException;
import com.vr.miniautorizador.domain.exceptions.SaldoInsuficienteException;
import com.vr.miniautorizador.domain.exceptions.SenhaInvalidaException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TransacaoController {

    private final AutorizarTransacaoUseCase autorizar;

    @PostMapping("/transacoes")
    public ResponseEntity<String> transacionar(@Valid @RequestBody TransacaoRequest req) {
        try {
            autorizar.autorizar(req.getNumeroCartao(), req.getSenhaCartao(), req.getValor());
            return ResponseEntity.status(HttpStatus.CREATED).body("OK");
        } catch (CartaoInexistenteException e) {
            return ResponseEntity.unprocessableEntity().body("CARTAO_INEXISTENTE");
        } catch (SenhaInvalidaException e) {
            return ResponseEntity.unprocessableEntity().body("SENHA_INVALIDA");
        } catch (SaldoInsuficienteException e) {
            return ResponseEntity.unprocessableEntity().body("SALDO_INSUFICIENTE");
        }
    }
}
