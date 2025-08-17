package com.vr.miniautorizador.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cartao", uniqueConstraints = {@UniqueConstraint(name="uk_cartao_numero", columnNames = "numero")})
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cartao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 32)
    private String numero;

    @Column(name = "senha_hash", nullable = false, length = 80)
    private String senhaHash;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;

    @Version
    private Long versao;

    public void debitar(BigDecimal valor) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("Valor inválido para débito");
        }
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("SALDO_INSUFICIENTE");
        }
        this.saldo = this.saldo.subtract(valor);
    }
}
