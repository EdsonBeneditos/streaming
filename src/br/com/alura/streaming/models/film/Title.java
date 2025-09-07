package br.com.alura.streaming.models.film;

import br.com.alura.streaming.exception.ErroDeConversaoDeAnoException;
import com.google.gson.annotations.SerializedName;

public class Title implements Comparable<Title>{
    @SerializedName("Title")
    private String nameFilm;
    @SerializedName("Year")
    private int yearRelease;
    private boolean includedInThePlan;
    private double sumOfRatings;
    private  int totalReviews;
    private int durationInMinutes;

    public Title(String nameFilm, int yearRelease) {
        this.nameFilm = nameFilm;
        this.yearRelease = yearRelease;
    }

    public Title(TitleOmdb myTitleOmdb) {
        this.nameFilm = myTitleOmdb.title();

        if (myTitleOmdb.year().length() > 4) {
            throw new ErroDeConversaoDeAnoException("Não consegui converter o ano");
        }
        this.yearRelease = Integer.valueOf(myTitleOmdb.year());
        this.durationInMinutes = Integer.valueOf(myTitleOmdb.runtime().substring(0,2));
    }

    public int getTotalReviews() {
        return totalReviews;
    }

    public String getNameFilm() {
        return nameFilm;
    }

    public int getYearRelease() {
        return yearRelease;
    }

    public boolean isIncludedInThePlan() {
        return includedInThePlan;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setNameFilm(String nameFilm) {
        this.nameFilm = nameFilm;
    }

    public void setYearRelease(int yearRelease) {
        this.yearRelease = yearRelease;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public void setIncludedInThePlan(boolean includedInThePlan) {
        this.includedInThePlan = includedInThePlan;
    }

    public void displaysTheTechnicalSheet(){
        System.out.println("nome do filmee: " + nameFilm);
        System.out.println("Ano de lançamento " + yearRelease);
    }

    public void avaliation (double review) {
        sumOfRatings += review;
        totalReviews++;
    }

    public double getRatings() {
        return sumOfRatings / 2;
    }


    @Override
    public int compareTo(Title otherTitle) {
        return this.getNameFilm().compareTo(otherTitle.getNameFilm());
    }

    @Override
    public String toString() {
        return "Title{" +
                "yearRelease=" + yearRelease +
                ", nameFilm='" + nameFilm + '\'' + ", durationInMinutes="
                + durationInMinutes +
                '}';
    }
}


