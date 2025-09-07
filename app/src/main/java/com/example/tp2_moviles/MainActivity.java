package com.example.tp2_moviles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.tp2_moviles.databinding.ActivityMainBinding;



public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm = new ViewModelProvider(this).get(MainActivityViewModel.class);

        binding.buscar.setOnClickListener(v -> {
            String nombre = binding.etLibros.getText().toString();
            vm.buscarLibro(nombre);
        });

        vm.getLibroEncontrado().observe(this, libro -> {
            if (libro != null) {
                Intent intent = new Intent(MainActivity.this, LibroActivity.class);
                intent.putExtra("libro", libro);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Libro no encontrado", Toast.LENGTH_SHORT).show();
            }
        });
    }
}