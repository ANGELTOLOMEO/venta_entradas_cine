package com.example.cineapp.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cineapp.R;
import com.example.cineapp.adapters.PeliculaAdapter;
import com.example.cineapp.models.Pelicula;

import java.util.ArrayList;
import java.util.List;

public class CartellaActivity extends AppCompatActivity {

    private RecyclerView recyclerPeliculas;
    private PeliculaAdapter adapter;
    private List<Pelicula> listaPeliculas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cartelera);

        recyclerPeliculas = findViewById(R.id.recyclerPeliculas);

        // Cargamos las películas de prueba
        listaPeliculas = obtenerPeliculasDePrueba();

        // Configuramos el adapter con el listener de click
        adapter = new PeliculaAdapter(this, listaPeliculas, pelicula -> {
            // Al hacer click → ir a DetalleActivity con los datos
            Intent intent = new Intent(CartellaActivity.this, DetalleActivity.class);
            intent.putExtra("id",        pelicula.getId());
            intent.putExtra("titulo",    pelicula.getTitulo());
            intent.putExtra("genero",    pelicula.getGenero());
            intent.putExtra("duracion",  pelicula.getDuracion());
            intent.putExtra("sinopsis",  pelicula.getSinopsis());
            intent.putExtra("imagen",    pelicula.getImagen());
            intent.putExtra("precio",    pelicula.getPrecio());
            startActivity(intent);
        });

        // Lista vertical
        recyclerPeliculas.setLayoutManager(new LinearLayoutManager(this));
        recyclerPeliculas.setAdapter(adapter);
    }

    // ── Datos de prueba (sin BD por ahora) ──
    private List<Pelicula> obtenerPeliculasDePrueba() {
        List<Pelicula> lista = new ArrayList<>();

        lista.add(new Pelicula(1,
                "Avengers: Endgame",
                "Acción / Aventura",
                181,
                "Los Vengadores restantes deben reunirse una vez más " +
                        "para revertir las acciones de Thanos y restaurar el equilibrio " +
                        "en el universo.",
                R.drawable.avengers,  // reemplaza con tu imagen
                18.00));

        lista.add(new Pelicula(2,
                "El Padrino",
                "Drama / Crimen",
                175,
                "La historia de la poderosa familia criminal Corleone " +
                        "narrada a través de generaciones de poder, lealtad y traición.",
                R.drawable.el_padrino,
                14.00));

        lista.add(new Pelicula(3,
                "Interstellar",
                "Ciencia Ficción",
                169,
                "Un equipo de exploradores viaja a través de un agujero " +
                        "de gusano en el espacio para asegurar la supervivencia " +
                        "de la humanidad.",
                R.drawable.interstellar,
                16.00));

        lista.add(new Pelicula(4,
                "El Rey León",
                "Animación / Familiar",
                118,
                "Simba, un joven cachorro de león, aprende sobre la vida " +
                        "y el amor mientras su reino cae en manos de su malvado tío Scar.",
                R.drawable.rey_leon,
                12.00));

        lista.add(new Pelicula(5,
                "Spider-Man: No Way Home",
                "Acción / Superhéroes", 148,
                "Peter Parker pide ayuda al Doctor Strange para " +
                        "que el mundo olvide que él es Spider-Man.",
                R.drawable.spiderman, 18.00));

        lista.add(new Pelicula(6,
                "Top Gun: Maverick",
                "Acción / Drama", 131,
                "Maverick regresa para entrenar a una nueva generación " +
                        "de pilotos para una misión imposible.",
                R.drawable.top_gun, 16.00));

        lista.add(new Pelicula(7,
                "El Origen",
                "Ciencia Ficción / Thriller", 148,
                "Un ladrón especializado en robar secretos del " +
                        "subconsciente recibe la tarea inversa: plantar " +
                        "una idea en la mente de su objetivo.",
                R.drawable.el_origen, 15.00));

        lista.add(new Pelicula(8,
                "Coco",
                "Animación / Familiar", 105,
                "Miguel, un niño que sueña con ser músico, " +
                        "se adentra accidentalmente en la Tierra de los Muertos " +
                        "y descubre la historia de su familia.",
                R.drawable.coco, 12.00));

        lista.add(new Pelicula(9,
                "John Wick",
                "Acción / Thriller", 101,
                "Un ex asesino a sueldo regresa de su retiro " +
                        "para vengarse de los gangsters que le robaron " +
                        "su auto y mataron a su perro.",
                R.drawable.john_wick, 15.00));


        return lista;
    }
}
