package com.example.tp2_moviles.modelo;

import java.io.Serializable;

public class Libro implements Serializable {
    private String nombre;
    private String autor;
    private double paginas;
    private double anio;
    private String genero;
    private int foto;

    public Libro(String nombre, String autor, double paginas, double anio, String genero, int foto) {
        this.nombre = nombre;
        this.autor = autor;
        this.paginas = paginas;
        this.anio = anio;
        this.genero = genero;
        this.foto = foto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getpaginas() {
        return paginas;
    }

    public void setpaginas(double paginas) {
        this.paginas = paginas;
    }

    public double getAnio() {
        return anio;
    }

    public void setAnio(double anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getFoto() {
        return foto;
    }

    public void setFoto(int foto) {
        this.foto = foto;
    }
}
