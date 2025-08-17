package com.vr.miniautorizador.application.services;

import com.vr.miniautorizador.application.usecases.CadastrarCartaoUseCase;
import com.vr.miniautorizador.domain.exceptions.CartaoJaExisteException;
import com.vr.miniautorizador.domain.model.Cartao;
import com.vr.miniautorizador.domain.ports.CartaoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CadastrarCartaoService implements CadastrarCartaoUseCase {

    private final CartaoRepositoryPort cartaoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void cadastrar(String numeroCartao, String senha) {
        cartaoRepository.findByNumero(numeroCartao).ifPresent(c -> {
            throw new CartaoJaExisteException(numeroCartao);
        });
        Cartao novo = Cartao.builder()
                .numero(numeroCartao)
                .senhaHash(passwordEncoder.encode(senha))
                .saldo(new BigDecimal("500.00"))
                .build();
        cartaoRepository.save(novo);
    }
}
