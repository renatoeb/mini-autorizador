package com.vr.miniautorizador.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CriarCartaoRequest {
    @NotBlank
    @Pattern(regexp = "\\d{16}", message = "numeroCartao deve ter 16 dígitos numéricos")
    private String numeroCartao;

    @NotBlank
    private String senha;
}
