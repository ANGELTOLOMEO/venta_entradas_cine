package com.example.cineapp.models;

public class Horario {

    private int id;
    private int peliculaId;   // relaciona con Pelicula
    private String hora;      // ejemplo: "15:30"
    private String sala;      // ejemplo: "Sala 2"

    // --- Constructor ---
    public Horario(int id, int peliculaId, String hora, String sala) {
        this.id = id;
        this.peliculaId = peliculaId;
        this.hora = hora;
        this.sala = sala;
    }

    // --- Getters ---
    public int getId()           { return id; }
    public int getPeliculaId()   { return peliculaId; }
    public String getHora()      { return hora; }
    public String getSala()      { return sala; }

    // --- toString útil para pasar datos entre Activities ---
    @Override
    public String toString() {
        return hora + " — " + sala;
    }
}