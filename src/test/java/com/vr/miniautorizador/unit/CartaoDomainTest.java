package com.vr.miniautorizador.unit;

import com.vr.miniautorizador.domain.model.Cartao;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class CartaoDomainTest {

    @Test
    void debitar_deve_subtrair_quando_saldo_suficiente() {
        Cartao c = Cartao.builder().saldo(new BigDecimal("100.00")).build();
        c.debitar(new BigDecimal("40.00"));
        assertThat(c.getSaldo()).isEqualByComparingTo("60.00");
    }

    @Test
    void debitar_deve_falhar_quando_saldo_insuficiente() {
        Cartao c = Cartao.builder().saldo(new BigDecimal("10.00")).build();
        assertThatThrownBy(() -> c.debitar(new BigDecimal("40.00")))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("SALDO_INSUFICIENTE");
    }
}
