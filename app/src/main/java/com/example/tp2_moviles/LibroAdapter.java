package com.example.tp2_moviles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp2_moviles.modelo.Libro;

import java.util.List;

public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.ViewHolder> {

    private Context context;
    private List<Libro> listaLibros;

    public LibroAdapter(Context context, List<Libro> listaLibros) {
        this.context = context;
        this.listaLibros = listaLibros;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.vista, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Libro libro = listaLibros.get(position);

        holder.tvNombre.setText(libro.getNombre());
        holder.tvAutor.setText(libro.getAutor());
        holder.tvGenero.setText(libro.getGenero());
        holder.tvPaginas.setText("Páginas: " + libro.getpaginas());
        holder.tvAnio.setText("Año: " + libro.getAnio());
        holder.foto.setImageResource(libro.getFoto());

    }

    @Override
    public int getItemCount() {
        return listaLibros.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView foto;
        TextView tvNombre, tvAutor, tvPaginas, tvAnio, tvGenero;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            foto = itemView.findViewById(R.id.foto);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            tvPaginas = itemView.findViewById(R.id.tvPaginas);
            tvAnio = itemView.findViewById(R.id.tvAnio);
            tvGenero = itemView.findViewById(R.id.tvGenero);
        }
    }
}
