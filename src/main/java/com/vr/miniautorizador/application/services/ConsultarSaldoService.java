package com.vr.miniautorizador.application.services;

import com.vr.miniautorizador.application.usecases.ConsultarSaldoUseCase;
import com.vr.miniautorizador.domain.exceptions.CartaoInexistenteException;
import com.vr.miniautorizador.domain.model.Cartao;
import com.vr.miniautorizador.domain.ports.CartaoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ConsultarSaldoService implements ConsultarSaldoUseCase {

    private final CartaoRepositoryPort cartaoRepository;

    @Override
    public BigDecimal consultar(String numeroCartao) {
        Cartao c = cartaoRepository.findByNumero(numeroCartao)
                .orElseThrow(() -> new CartaoInexistenteException(numeroCartao));
        return c.getSaldo();
    }
}
