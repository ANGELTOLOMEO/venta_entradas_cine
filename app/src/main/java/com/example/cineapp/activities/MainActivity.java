package com.example.cineapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cineapp.R;

public class MainActivity extends AppCompatActivity {

    // Declaramos los botones
    private Button btnVerCartelera;
    private Button btnHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectamos los botones con el XML
        btnVerCartelera = findViewById(R.id.btnVerCartelera);
        btnHistorial    = findViewById(R.id.btnHistorial);

        // ── Botón: ir a la cartelera ──
        btnVerCartelera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CartellaActivity.class);
                startActivity(intent);
            }
        });

        // ── Botón: ir al historial de compras ──
        btnHistorial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HistorialActivity.class);
                startActivity(intent);
            }
        });
    }
}