package com.example.cineapp.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.cineapp.R;
import com.example.cineapp.models.Asiento;

import java.util.ArrayList;
import java.util.List;

public class AsientosActivity extends AppCompatActivity {

    private GridView gridAsientos;
    private TextView tvResumen;
    private Button btnConfirmar;

    private List<Asiento> listaAsientos;
    private List<Asiento> asientosSeleccionados = new ArrayList<>();

    private String horario, tituloPelicula;
    private double precioPorAsiento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asientos);

        // ── Recibir datos ──
        horario          = getIntent().getStringExtra("horario");
        tituloPelicula   = getIntent().getStringExtra("tituloPelicula");
        precioPorAsiento = getIntent().getDoubleExtra("precio", 0);

        gridAsientos = findViewById(R.id.gridAsientos);
        tvResumen    = findViewById(R.id.tvResumenAsientos);
        btnConfirmar = findViewById(R.id.btnConfirmar);

        // ── Generar asientos ──
        listaAsientos = generarAsientos();

        // ── Adapter de la grilla ──
        BaseAdapter asientoAdapter = new BaseAdapter() {

            @Override public int getCount()  { return listaAsientos.size(); }
            @Override public Object getItem(int pos) { return listaAsientos.get(pos); }
            @Override public long getItemId(int pos) { return pos; }

            @Override
            public android.view.View getView(int pos,
                                             android.view.View convertView, android.view.ViewGroup parent) {

                TextView tv;
                if (convertView == null) {
                    tv = (TextView) getLayoutInflater()
                            .inflate(R.layout.item_asiento, parent, false);
                } else {
                    tv = (TextView) convertView;
                }

                Asiento asiento = listaAsientos.get(pos);
                tv.setText(asiento.getNombre());

                // Color según estado
                switch (asiento.getEstado()) {
                    case DISPONIBLE:
                        tv.setBackgroundColor(
                                ContextCompat.getColor(AsientosActivity.this,
                                        R.color.verde_asiento));
                        break;
                    case SELECCIONADO:
                        tv.setBackgroundColor(
                                ContextCompat.getColor(AsientosActivity.this,
                                        R.color.azul_asiento));
                        break;
                    case OCUPADO:
                        tv.setBackgroundColor(
                                ContextCompat.getColor(AsientosActivity.this,
                                        R.color.rojo_asiento));
                        break;
                }
                return tv;
            }
        };

        gridAsientos.setAdapter(asientoAdapter);

        // ── Click en asiento ──
        gridAsientos.setOnItemClickListener((parent, view, position, id) -> {
            Asiento asiento = listaAsientos.get(position);

            if (asiento.getEstado() == Asiento.Estado.OCUPADO) {
                Toast.makeText(this, "Este asiento está ocupado",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Alternar seleccionado / disponible
            if (asiento.getEstado() == Asiento.Estado.DISPONIBLE) {
                asiento.setEstado(Asiento.Estado.SELECCIONADO);
                asientosSeleccionados.add(asiento);
            } else {
                asiento.setEstado(Asiento.Estado.DISPONIBLE);
                asientosSeleccionados.remove(asiento);
            }

            asientoAdapter.notifyDataSetChanged();
            actualizarResumen();
        });

        // ── Botón confirmar ──
        btnConfirmar.setOnClickListener(v -> {
            if (asientosSeleccionados.isEmpty()) {
                Toast.makeText(this, "Selecciona al menos un asiento",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Construir string con nombres: "A1, A2, B3"
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < asientosSeleccionados.size(); i++) {
                sb.append(asientosSeleccionados.get(i).getNombre());
                if (i < asientosSeleccionados.size() - 1) sb.append(", ");
            }

            double total = precioPorAsiento * asientosSeleccionados.size();

            Intent intent = new Intent(this, ConfirmacionActivity.class);
            intent.putExtra("pelicula", tituloPelicula);
            intent.putExtra("horario",  horario);
            intent.putExtra("asientos", sb.toString());
            intent.putExtra("total",    total);
            startActivity(intent);
        });
    }

    // ── Actualiza el texto del resumen ──
    private void actualizarResumen() {
        if (asientosSeleccionados.isEmpty()) {
            tvResumen.setText("Selecciona al menos un asiento");
        } else {
            double total = precioPorAsiento * asientosSeleccionados.size();
            tvResumen.setText(asientosSeleccionados.size() + " asiento(s) — " +
                    "Total: S/. " + String.format("%.2f", total));
        }
    }

    // ── Genera la grilla: filas A-E, columnas 1-6 ──
    // Algunos asientos aleatorios marcados como ocupados
    private List<Asiento> generarAsientos() {
        List<Asiento> lista = new ArrayList<>();
        String[] filas = {"A", "B", "C", "D", "E"};

        for (String fila : filas) {
            for (int num = 1; num <= 6; num++) {
                // Ocupar algunos asientos de ejemplo
                boolean ocupado = (fila.equals("B") && (num == 2 || num == 3)) ||
                        (fila.equals("C") && num == 5) ||
                        (fila.equals("D") && (num == 1 || num == 4));

                lista.add(new Asiento(fila, num,
                        ocupado ? Asiento.Estado.OCUPADO : Asiento.Estado.DISPONIBLE));
            }
        }
        return lista;
    }
}