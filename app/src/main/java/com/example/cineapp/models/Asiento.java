package com.example.cineapp.models;

public class Asiento {

    // Estado posible de un asiento
    public enum Estado {
        DISPONIBLE,
        OCUPADO,
        SELECCIONADO   // el usuario lo eligió en esta sesión
    }

    private String fila;       // "A", "B", "C"...
    private int numero;        // 1, 2, 3...
    private Estado estado;

    // --- Constructor ---
    public Asiento(String fila, int numero, Estado estado) {
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
    }

    // --- Getters y Setter de estado ---
    public String getFila()   { return fila; }
    public int getNumero()    { return numero; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    // --- Nombre legible: "A3", "B7" ---
    public String getNombre() {
        return fila + numero;
    }
}