package com.vr.miniautorizador.application.usecases;

import java.math.BigDecimal;

public interface AutorizarTransacaoUseCase {
    void autorizar(String numeroCartao, String senha, BigDecimal valor);
}