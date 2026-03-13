package com.example.cineapp.models;

public class Compra {

    private int id;            // autoincremental desde SQLite
    private String pelicula;   // nombre de la película
    private String horario;    // "15:30 — Sala 2"
    private String asientos;   // "A1, A2, B3"
    private double total;      // precio total pagado
    private String fecha;      // fecha de la compra

    // --- Constructor sin ID (para insertar nuevo) ---
    public Compra(String pelicula, String horario,
                  String asientos, double total, String fecha) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.asientos = asientos;
        this.total = total;
        this.fecha = fecha;
    }

    // --- Constructor con ID (para leer desde BD) ---
    public Compra(int id, String pelicula, String horario,
                  String asientos, double total, String fecha) {
        this.id = id;
        this.pelicula = pelicula;
        this.horario = horario;
        this.asientos = asientos;
        this.total = total;
        this.fecha = fecha;
    }

    // --- Getters ---
    public int getId()          { return id; }
    public String getPelicula() { return pelicula; }
    public String getHorario()  { return horario; }
    public String getAsientos() { return asientos; }
    public double getTotal()    { return total; }
    public String getFecha()    { return fecha; }
}