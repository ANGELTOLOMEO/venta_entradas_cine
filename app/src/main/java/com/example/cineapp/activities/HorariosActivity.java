package com.example.cineapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cineapp.R;
import com.example.cineapp.models.Horario;

import java.util.ArrayList;
import java.util.List;

public class HorariosActivity extends AppCompatActivity {

    private RecyclerView recyclerHorarios;
    private TextView tvTitulo;

    private int peliculaId;
    private String tituloPelicula;
    private double precio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_horarios);

        // ── Recibir datos ──
        peliculaId      = getIntent().getIntExtra("peliculaId", 0);
        tituloPelicula  = getIntent().getStringExtra("titulo");
        precio          = getIntent().getDoubleExtra("precio", 0);

        tvTitulo = findViewById(R.id.tvHorariosTitulo);
        tvTitulo.setText("Horarios — " + tituloPelicula);

        recyclerHorarios = findViewById(R.id.recyclerHorarios);
        recyclerHorarios.setLayoutManager(new LinearLayoutManager(this));

        // ── Horarios de prueba ──
        List<Horario> horarios = getHorariosDePrueba();

        // ── Adapter inline simple ──
        recyclerHorarios.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {

            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(
                    android.view.ViewGroup parent, int viewType) {
                android.view.View v = android.view.LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_horario, parent, false);
                return new RecyclerView.ViewHolder(v) {};
            }

            @Override
            public void onBindViewHolder(
                    RecyclerView.ViewHolder holder, int position) {
                Horario h = horarios.get(position);

                TextView tvHora = holder.itemView.findViewById(R.id.tvHora);
                TextView tvSala = holder.itemView.findViewById(R.id.tvSala);
                tvHora.setText(h.getHora());
                tvSala.setText(h.getSala());

                // Click → ir a AsientosActivity
                holder.itemView.setOnClickListener(v -> {
                    Intent intent = new Intent(
                            HorariosActivity.this, AsientosActivity.class);
                    intent.putExtra("horario",        h.toString());
                    intent.putExtra("tituloPelicula", tituloPelicula);
                    intent.putExtra("precio",         precio);
                    startActivity(intent);
                });
            }

            @Override
            public int getItemCount() { return horarios.size(); }
        });
    }

    private List<Horario> getHorariosDePrueba() {
        List<Horario> lista = new ArrayList<>();
        lista.add(new Horario(1, peliculaId, "13:00", "Sala 1"));
        lista.add(new Horario(2, peliculaId, "15:30", "Sala 2"));
        lista.add(new Horario(3, peliculaId, "18:00", "Sala IMAX"));
        lista.add(new Horario(4, peliculaId, "20:30", "Sala 1"));
        lista.add(new Horario(5, peliculaId, "22:45", "Sala 3"));
        return lista;
    }
}