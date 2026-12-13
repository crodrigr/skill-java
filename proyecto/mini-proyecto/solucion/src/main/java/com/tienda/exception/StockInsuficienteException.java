package com.tienda.exception;

public class StockInsuficienteException extends Exception {

    public StockInsuficienteException(String nombre, int disponible) {
        super("No hay stock suficiente de " + nombre + ": quedan " + disponible);
    }
}
