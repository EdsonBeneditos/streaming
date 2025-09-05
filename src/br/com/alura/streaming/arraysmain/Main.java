package br.com.alura.streaming.arraysmain;

import br.com.alura.streaming.calculation.FilterRecommendation;
import br.com.alura.streaming.calculation.Timecalculator;
import br.com.alura.streaming.models.film.Episode;
import br.com.alura.streaming.models.film.Film;
import br.com.alura.streaming.models.film.Series;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Film myFilm = new Film("O poderoso chefão", 1970);
        myFilm.setDurationInMinutes(190);
        myFilm.setIncludedInThePlan(true);

        myFilm.displaysTheTechnicalSheet();
        myFilm.avaliation(8.5);
        myFilm.avaliation(5);
        myFilm.avaliation(10);
        //System.out.println(myFilm.sumOfRatings);
        //System.out.println(myFilm.getRatings());
        System.out.println("Total de avaliações: " + myFilm.getTotalReviews());
        System.out.println(myFilm.getRatings());

        Series lost = new Series("lost", 2000);
        lost.displaysTheTechnicalSheet();
        lost.setSeasons(15);
        lost.setEpisodesPerSeason(20);
        lost.setMinutesPerEpisode(45);
        System.out.println("Duração " + lost.getDurationInMinutes());

        Film anotherFilm = new Film("Scarface", 1970);
        anotherFilm.setDurationInMinutes(190);

        var filmeEdson = new Film("Harry potter", 2003);
        filmeEdson.setDurationInMinutes(180);
        filmeEdson.avaliation(10);

        Timecalculator calculator = new Timecalculator();
        calculator.includes(myFilm);
        calculator.includes(anotherFilm);
        calculator.includes(lost);
        System.out.println(calculator.getTotalTime());

        FilterRecommendation filter = new FilterRecommendation();
        filter.filter(myFilm);

        Episode episode = new Episode();
        episode.setNumber(1);
        episode.setSerie(lost);
        episode.setTotalViews(500);
        filter.filter(episode);

        ArrayList<Film> listaDeFilme = new ArrayList<>();
        listaDeFilme.add(myFilm);
        listaDeFilme.add(anotherFilm);
        listaDeFilme.add(filmeEdson);
        System.out.println("Tamanho da lista: " + listaDeFilme.size());
        System.out.println(listaDeFilme);
        System.out.println("Primeiro filme da lista: " + listaDeFilme.get(0).toString());





    }
}
