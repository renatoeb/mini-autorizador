package com.vr.miniautorizador.application.services;

import com.vr.miniautorizador.application.usecases.AutorizarTransacaoUseCase;
import com.vr.miniautorizador.domain.exceptions.CartaoInexistenteException;
import com.vr.miniautorizador.domain.exceptions.SaldoInsuficienteException;
import com.vr.miniautorizador.domain.exceptions.SenhaInvalidaException;
import com.vr.miniautorizador.domain.model.Cartao;
import com.vr.miniautorizador.domain.model.Transacao;
import com.vr.miniautorizador.domain.ports.CartaoRepositoryPort;
import com.vr.miniautorizador.domain.ports.TransacaoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class AutorizarTransacaoService implements AutorizarTransacaoUseCase {

    private final CartaoRepositoryPort cartaoRepository;
    private final TransacaoRepositoryPort transacaoRepository;
    private final PasswordEncoder passwordEncoder;

    private static final int MAX_RETRY = 3;

    @Override
    @Transactional
    public void autorizar(String numeroCartao, String senha, BigDecimal valor) {
        int attempt = 0;
        while (true) {
            try {
                Cartao cartao = cartaoRepository.findByNumero(numeroCartao)
                        .orElseThrow(() -> new CartaoInexistenteException(numeroCartao));

                if (!passwordEncoder.matches(senha, cartao.getSenhaHash())) {
                    throw new SenhaInvalidaException();
                }

                try {
                    cartao.debitar(valor);
                } catch (IllegalStateException e) {
                    throw new SaldoInsuficienteException();
                }

                cartaoRepository.save(cartao);
                transacaoRepository.save(Transacao.builder()
                        .cartao(cartao)
                        .valor(valor)
                        .criadaEm(OffsetDateTime.now())
                        .build());
                return;
            } catch (OptimisticLockingFailureException ex) {
                attempt++;
                if (attempt >= MAX_RETRY) {
                    throw new SaldoInsuficienteException();
                }
            }
        }
    }
}
