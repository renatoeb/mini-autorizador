package com.vr.miniautorizador.api.controller;

import com.vr.miniautorizador.api.dto.CriarCartaoRequest;
import com.vr.miniautorizador.application.usecases.CadastrarCartaoUseCase;
import com.vr.miniautorizador.application.usecases.ConsultarSaldoUseCase;
import com.vr.miniautorizador.domain.exceptions.CartaoJaExisteException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@RestController
@RequiredArgsConstructor
public class CartaoController {

    private final CadastrarCartaoUseCase cadastrarCartao;
    private final ConsultarSaldoUseCase consultarSaldo;

    @PostMapping("/cartoes")
    public ResponseEntity<?> criar(@Valid @RequestBody CriarCartaoRequest req) {
        try {
            cadastrarCartao.cadastrar(req.getNumeroCartao(), req.getSenha());
            return ResponseEntity.status(HttpStatus.CREATED).body(req);
        } catch (CartaoJaExisteException e) {
            return ResponseEntity.unprocessableEntity().body(req);
        }
    }

    @GetMapping("/cartoes/{numero}")
    public ResponseEntity<String> saldo(@PathVariable String numero) {
        BigDecimal saldo = consultarSaldo.consultar(numero);
        DecimalFormat df = new DecimalFormat("0.00");
        return ResponseEntity.ok(df.format(saldo));
    }
}
