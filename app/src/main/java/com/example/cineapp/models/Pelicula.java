package com.example.cineapp.models;

public class Pelicula {

    // --- Atributos ---
    private int id;
    private String titulo;
    private String genero;
    private int duracion;      // en minutos
    private String sinopsis;
    private int imagen;        // R.drawable.nombre_imagen
    private double precio;

    // --- Constructor completo ---
    public Pelicula(int id, String titulo, String genero,
                    int duracion, String sinopsis, int imagen, double precio) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.sinopsis = sinopsis;
        this.imagen = imagen;
        this.precio = precio;
    }

    // --- Getters ---
    public int getId()          { return id; }
    public String getTitulo()   { return titulo; }
    public String getGenero()   { return genero; }
    public int getDuracion()    { return duracion; }
    public String getSinopsis() { return sinopsis; }
    public int getImagen()      { return imagen; }
    public double getPrecio()   { return precio; }
}