package com.example.segurplus1.dao;

public class PersistenciaException extends RuntimeException {
    public PersistenciaException(String message) {
        super(message);
    }
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
