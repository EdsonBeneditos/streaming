package br.com.alura.streaming.models.film;

import br.com.alura.streaming.calculation.Classification;

public class Film extends Title implements Classification {
    private String director;

    public Film(String nameFilm, int yearRelease) {
        super(nameFilm, yearRelease);
    }


    public String getDirector() {

        return director;
    }

    public void setDirector(String director) {

        this.director = director;
    }

    @Override
    public int getClassify() {
        return (int) getTotalReviews() / 2;
    }

    @Override
    public String toString() {
        return "Filme: " + this.getNameFilm() + " (" + this.getYearRelease() + ")";
    }
}