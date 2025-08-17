package com.vr.miniautorizador.infrastructure.persistence.jpa;

import com.vr.miniautorizador.domain.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoJpaRepository extends JpaRepository<Transacao, Long> {
}