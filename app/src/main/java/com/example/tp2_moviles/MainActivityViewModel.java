package com.example.tp2_moviles;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.tp2_moviles.modelo.Libro;

import java.util.ArrayList;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
    private MutableLiveData<Libro> libroEncontrado;
    private List<Libro> listaLibros;

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
        listaLibros = new ArrayList<>();
        listaLibros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 471,1967,"Novela", R.drawable.libro1));
        listaLibros.add(new Libro("El señor de los anillos", "J.R.R Tolkien", 560,1954,"Fantasía", R.drawable.libro2));
        listaLibros.add(new Libro("Un mundo feliz", "Aldous Huxley", 256 ,1932,"Ciencia ficción", R.drawable.libro3));
    }

    public LiveData<Libro> getLibroEncontrado() {
        if (libroEncontrado == null) {
            libroEncontrado = new MutableLiveData<>();
        }
        return libroEncontrado;
    }

    public void buscarLibro(String nombre) {
        for (Libro l : listaLibros) {
            if (l.getNombre().equalsIgnoreCase(nombre.trim())) {
                libroEncontrado.setValue(l);
                return;
            }
        }
        libroEncontrado.setValue(null);
    }
}
