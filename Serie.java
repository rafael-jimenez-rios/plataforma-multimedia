package org.example;

public class Serie extends Contenido{
    private int numTemporadas;

    public Serie(String titulo, String genero, double duracion, int numTemporadas) {
        super(titulo, genero, duracion);
        setNumTemporadas(numTemporadas);
    }

    public int getNumTemporadas()
    {
        return numTemporadas;
    }

    public void setNumTemporadas(int numTemporadas) {
        this.numTemporadas = numTemporadas;
    }

    @Override
    public String reproducirCont() {
        return "Reproduciendo serie";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Serie{" +
                "num_temporadas=" + numTemporadas +
                '}';
    }
}
