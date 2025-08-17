package com.vr.miniautorizador.infrastructure.persistence.jpa;

import com.vr.miniautorizador.domain.model.Cartao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartaoJpaRepository extends JpaRepository<Cartao, Long> {
    Optional<Cartao> findByNumero(String numero);
}