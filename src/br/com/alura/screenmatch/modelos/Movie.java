package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classification;

public class Movie extends Title implements Classification {
    private String director;

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    @Override
    public int getClassification() {
        return (int) catchAverage()/2;
    }
}