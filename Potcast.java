package org.example;

public class Potcast extends Contenido{
    private String nombrePresentador;

    public Potcast(String titulo, String genero, double duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        setNombrePresentador(nombrePresentador);
    }

    public String getNombrePresentador() {
        return nombrePresentador;
    }

    public void setNombrePresentador(String nombrePresentador) {
        this.nombrePresentador = nombrePresentador;
    }

    @Override
    public String reproducirCont() {
        return "Reproduciendo podcast";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Potcast{" +
                "nombrePresentador='" + nombrePresentador + '\n' +
                '}';
    }
}
