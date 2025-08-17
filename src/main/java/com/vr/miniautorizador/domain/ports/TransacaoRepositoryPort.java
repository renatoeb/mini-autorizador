package com.vr.miniautorizador.domain.ports;

import com.vr.miniautorizador.domain.model.Transacao;

public interface TransacaoRepositoryPort {
    Transacao save(Transacao transacao);
}