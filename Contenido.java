package org.example;

public abstract class Contenido {

    private String titulo;
    private String genero;
    private double duracion;

    public Contenido(String titulo, String genero, double duracion) {
        setDuracion(duracion);
        setGenero(genero);
        setTitulo(titulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public abstract String reproducirCont();

    @Override
    public String toString() {
        return "Contenido{" +
                "Titulo='" + titulo + '\n' +
                ", Genero='" + genero + '\n' +
                ", Duracion=" + duracion +
                '}';
    }
}
