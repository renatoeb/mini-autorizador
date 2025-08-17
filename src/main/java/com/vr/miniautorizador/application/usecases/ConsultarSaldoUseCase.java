package com.vr.miniautorizador.application.usecases;

import java.math.BigDecimal;

public interface ConsultarSaldoUseCase {
    BigDecimal consultar(String numeroCartao);
}