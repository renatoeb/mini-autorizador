package com.vr.miniautorizador.infrastructure.persistence.repository;

import com.vr.miniautorizador.domain.model.Cartao;
import com.vr.miniautorizador.domain.ports.CartaoRepositoryPort;
import com.vr.miniautorizador.infrastructure.persistence.jpa.CartaoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CartaoRepositoryAdapter implements CartaoRepositoryPort {

    private final CartaoJpaRepository jpa;

    @Override
    public Optional<Cartao> findByNumero(String numero) {
        return jpa.findByNumero(numero);
    }

    @Override
    public Cartao save(Cartao cartao) {
        return jpa.save(cartao);
    }
}