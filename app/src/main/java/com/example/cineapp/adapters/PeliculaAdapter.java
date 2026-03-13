package com.example.cineapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cineapp.R;
import com.example.cineapp.models.Pelicula;

import java.util.List;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.ViewHolder> {

    private Context context;
    private List<Pelicula> peliculas;
    private OnPeliculaClickListener listener;

    // ── Interfaz para manejar el click desde la Activity ──
    public interface OnPeliculaClickListener {
        void onPeliculaClick(Pelicula pelicula);
    }

    // ── Constructor ──
    public PeliculaAdapter(Context context, List<Pelicula> peliculas,
                           OnPeliculaClickListener listener) {
        this.context   = context;
        this.peliculas = peliculas;
        this.listener  = listener;
    }

    // ── ViewHolder: representa cada tarjeta ──
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPelicula;
        TextView tvTitulo, tvGenero, tvDuracion, tvPrecio;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPelicula = itemView.findViewById(R.id.imgPelicula);
            tvTitulo    = itemView.findViewById(R.id.tvTitulo);
            tvGenero    = itemView.findViewById(R.id.tvGenero);
            tvDuracion  = itemView.findViewById(R.id.tvDuracion);
            tvPrecio    = itemView.findViewById(R.id.tvPrecio);
        }
    }

    // ── Infla (crea) cada tarjeta ──
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_pelicula, parent, false);
        return new ViewHolder(view);
    }

    // ── Rellena cada tarjeta con datos ──
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pelicula pelicula = peliculas.get(position);

        holder.tvTitulo.setText(pelicula.getTitulo());
        holder.tvGenero.setText(pelicula.getGenero());
        holder.tvDuracion.setText("⏱ " + pelicula.getDuracion() + " min");
        holder.tvPrecio.setText("Desde S/. " +
                String.format("%.2f", pelicula.getPrecio()));
        holder.imgPelicula.setImageResource(pelicula.getImagen());

        // Click en la tarjeta → notifica a la Activity
        holder.itemView.setOnClickListener(v -> listener.onPeliculaClick(pelicula));
    }

    @Override
    public int getItemCount() {
        return peliculas.size();
    }
}