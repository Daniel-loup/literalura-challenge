package com.lopez.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private String autor;
    private String idioma;
    private Double descargas;

    public Libro() {}

    public Libro(String t, String a, String i, Double d) {
        this.titulo = t;
        this.autor = a;
        this.idioma = i;
        this.descargas = d;
    }

    // --- GETTERS (Muy importantes para el menú) ---
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIdioma() { return idioma; }
    public Double getDescargas() { return descargas; }

    // --- SETTERS ---
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public void setDescargas(Double descargas) { this.descargas = descargas; }

    @Override
    public String toString() {
        return String.format("----- LIBRO -----\nTitulo: %s\nAutor: %s\nIdioma: %s\nDescargas: %.2f\n-----------------",
                titulo, autor, idioma, descargas);
    }
}