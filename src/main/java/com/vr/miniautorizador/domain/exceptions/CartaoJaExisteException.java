package com.vr.miniautorizador.domain.exceptions;
public class CartaoJaExisteException extends RuntimeException {
    public CartaoJaExisteException(String numero) { super("Cartão já existe: " + numero); }
}