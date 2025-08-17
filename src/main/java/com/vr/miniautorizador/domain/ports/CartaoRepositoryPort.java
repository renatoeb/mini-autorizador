package com.vr.miniautorizador.domain.ports;

import com.vr.miniautorizador.domain.model.Cartao;
import java.util.Optional;

public interface CartaoRepositoryPort {
    Optional<Cartao> findByNumero(String numero);
    Cartao save(Cartao cartao);
}