package com.nataliguillen.Fideflix_nataliguillenrodriguez;

public class UsuarioNoExisteException extends Exception {

    public UsuarioNoExisteException(String mensaje) {
        super(mensaje);
    }
}
