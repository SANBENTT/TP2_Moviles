package com.example.tp2_moviles;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp2_moviles.databinding.ActivityMainBinding;
import com.example.tp2_moviles.databinding.VistaBinding;
import com.example.tp2_moviles.modelo.Libro;

public class LibroActivity extends AppCompatActivity {
    private VistaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = VistaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Libro libro = (Libro) getIntent().getSerializableExtra("libro");

        if (libro != null) {
            binding.tvNombre.setText(libro.getNombre());
            binding.tvAutor.setText(libro.getAutor());
            binding.tvPaginas.setText("Páginas: " + libro.getpaginas());
            binding.tvAnio.setText("Año: " + libro.getAnio());
            binding.tvGenero.setText("Género: " + libro.getGenero());
            binding.foto.setImageResource(libro.getFoto());
        }

        binding.btAtras.setOnClickListener(v -> finish());
    }
}
