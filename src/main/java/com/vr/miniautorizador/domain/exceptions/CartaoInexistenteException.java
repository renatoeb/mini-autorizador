package com.vr.miniautorizador.domain.exceptions;
public class CartaoInexistenteException extends RuntimeException {
    public CartaoInexistenteException(String numero) { super("CARTAO_INEXISTENTE"); }
}