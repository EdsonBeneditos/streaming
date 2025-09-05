package br.com.alura.streaming.models.film;

import br.com.alura.streaming.calculation.Classification;

public class Series extends Title implements Classification {
    private int seasons;
    private int episodesPerSeason;
    private boolean active;
    private int minutesPerEpisode;

    public Series(String nameFilm, int yearRelease) {
        super(nameFilm, yearRelease);
    }


    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    public int getEpisodesPerSeason() {
        return episodesPerSeason;
    }

    public void setEpisodesPerSeason(int episodesPerSeason) {
        this.episodesPerSeason = episodesPerSeason;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getMinutesPerEpisode() {
        return minutesPerEpisode;
    }

    public void setMinutesPerEpisode(int minutesPerEpisode) {
        this.minutesPerEpisode = minutesPerEpisode;
    }

    @Override
    public int getDurationInMinutes() {
        return seasons * episodesPerSeason * minutesPerEpisode / 3;
    }

    @Override
    public int getClassify() {
        return (int) getTotalReviews() / 2;
    }

    @Override
    public String toString() {
        return "Série: " + this.getNameFilm() + " (" + this.getYearRelease() + ")";
    }
}
