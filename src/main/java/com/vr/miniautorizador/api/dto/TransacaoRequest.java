package com.vr.miniautorizador.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransacaoRequest {

    @NotBlank
    @Pattern(regexp = "\\d{16}", message = "numeroCartao deve ter 16 dígitos numéricos")
    private String numeroCartao;

    @NotBlank
    private String senhaCartao;

    @DecimalMin(value = "0.01")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal valor;
}
