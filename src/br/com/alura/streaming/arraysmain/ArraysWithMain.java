package br.com.alura.streaming.arraysmain;

import br.com.alura.streaming.models.film.Film;
import br.com.alura.streaming.models.film.Series;
import br.com.alura.streaming.models.film.Title;

import java.util.*;

public class ArraysWithMain {
    public static void main(String[] args) {
        Film myFilm = new Film("O poderoso chefão", 1970);
        myFilm.avaliation(9);
        Film anotherFilm = new Film("Scarface", 1970);
        anotherFilm.avaliation(8);
        var filmeEdson = new Film("Harry potter", 2003);
        filmeEdson.avaliation(10);
        Series lost = new Series("lost", 2000);


        List<Title> list = new LinkedList<>();
        list.add(myFilm);
        list.add(anotherFilm);
        list.add(filmeEdson);
        list.add(lost);
        for (Title item: list) {
            System.out.println(item.getNameFilm());
           if (item instanceof Film film && film.getRatings() > 2) {
               System.out.println("Classificação: " + filmeEdson.getRatings());
           }


        }

        ArrayList<String> searchForArtist = new ArrayList<>();
        searchForArtist.add("Edson");
        searchForArtist.add("Paulo");
        searchForArtist.add("Jacque");
        System.out.println(searchForArtist);

        Collections.sort(searchForArtist);
        System.out.println("Depois da ordenação");
        System.out.println(searchForArtist);

        Collections.sort(list);
        System.out.println("Lista de filme ordenada: ");
        System.out.println(list);

        list.sort(Comparator.comparing(Title::getYearRelease));
        System.out.println("Ordenando por ano");
        System.out.println(list);



    }
}
