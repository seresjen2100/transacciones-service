package com.transacciones.service.exceptions;

public class ReversionVencidaException extends RuntimeException{
    public ReversionVencidaException(String mensaje){super(mensaje);}
}