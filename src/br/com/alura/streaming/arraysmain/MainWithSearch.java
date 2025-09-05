package br.com.alura.streaming.arraysmain;

import br.com.alura.streaming.exception.ErroDeConversaoDeAnoException;
import br.com.alura.streaming.models.film.Title;
import br.com.alura.streaming.models.film.TitleOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainWithSearch {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner reading = new Scanner(System.in);
        String search = "";
        List<Title> tittles = new ArrayList<>();

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        while (!search.equalsIgnoreCase("sair")) {


            System.out.println("Search for a movie: ");
            search = reading.nextLine();

            if (search.equalsIgnoreCase("sair")) {
                break;
            }

            String address = "https://www.omdbapi.com/?t=" + search.replace(" ", "+") + "&apikey=c7adb140";


            try {
                HttpClient client = HttpClient.newHttpClient();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(address))
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body();
                System.out.println(json);


                TitleOmdb myTitleOmdb = gson.fromJson(json, TitleOmdb.class);
                System.out.println(myTitleOmdb);
                //try {
                Title myTitle = new Title(myTitleOmdb);
                System.out.println("Titulo ja convertido: ");
                System.out.println(myTitle);


               tittles.add(myTitle);
            } catch (NumberFormatException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Argumento invalido na busca");

            } catch (ErroDeConversaoDeAnoException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Aconteceu algo e nao sei o que ");
            }



        }

        System.out.println(tittles);

        FileWriter writing = new FileWriter("Filmes.json");
        writing.write(gson.toJson(tittles));
        writing.close();
        System.out.println("Programa finalizou corretamente!");
    }
}
