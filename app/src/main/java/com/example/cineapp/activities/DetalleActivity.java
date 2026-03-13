package com.example.cineapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cineapp.R;

public class DetalleActivity extends AppCompatActivity {

    // Vistas
    private ImageView imgDetalle;
    private TextView tvTitulo, tvGenero, tvDuracion, tvSinopsis, tvPrecio;
    private Button btnVerHorarios;

    // Datos recibidos
    private int peliculaId;
    private String titulo, genero, sinopsis;
    private int duracion, imagen;
    private double precio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        // ── 1. Recibir datos del Intent ──
        Bundle datos = getIntent().getExtras();
        peliculaId = datos.getInt("id");
        titulo     = datos.getString("titulo");
        genero     = datos.getString("genero");
        duracion   = datos.getInt("duracion");
        sinopsis   = datos.getString("sinopsis");
        imagen     = datos.getInt("imagen");
        precio     = datos.getDouble("precio");

        // ── 2. Conectar vistas ──
        imgDetalle    = findViewById(R.id.imgDetalle);
        tvTitulo      = findViewById(R.id.tvDetalleTitulo);
        tvGenero      = findViewById(R.id.tvDetalleGenero);
        tvDuracion    = findViewById(R.id.tvDetalleDuracion);
        tvSinopsis    = findViewById(R.id.tvDetalleSinopsis);
        tvPrecio      = findViewById(R.id.tvDetallePrecio);
        btnVerHorarios = findViewById(R.id.btnVerHorarios);

        // ── 3. Mostrar datos en pantalla ──
        imgDetalle.setImageResource(imagen);
        tvTitulo.setText(titulo);
        tvGenero.setText(genero);
        tvDuracion.setText("⏱ " + duracion + " min");
        tvSinopsis.setText(sinopsis);
        tvPrecio.setText("Desde S/. " + String.format("%.2f", precio));

        // ── 4. Botón → ir a Horarios ──
        btnVerHorarios.setOnClickListener(v -> {
            Intent intent = new Intent(DetalleActivity.this, HorariosActivity.class);
            // Pasamos los datos necesarios para las siguientes pantallas
            intent.putExtra("peliculaId", peliculaId);
            intent.putExtra("titulo",     titulo);
            intent.putExtra("precio",     precio);
            startActivity(intent);
        });
    }
}
