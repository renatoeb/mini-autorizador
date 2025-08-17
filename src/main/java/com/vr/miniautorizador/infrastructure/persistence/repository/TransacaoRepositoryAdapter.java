package com.vr.miniautorizador.infrastructure.persistence.repository;

import com.vr.miniautorizador.domain.model.Transacao;
import com.vr.miniautorizador.domain.ports.TransacaoRepositoryPort;
import com.vr.miniautorizador.infrastructure.persistence.jpa.TransacaoJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransacaoRepositoryAdapter implements TransacaoRepositoryPort {

    private final TransacaoJpaRepository jpa;

    @Override
    public Transacao save(Transacao transacao) {
        return jpa.save(transacao);
    }
}