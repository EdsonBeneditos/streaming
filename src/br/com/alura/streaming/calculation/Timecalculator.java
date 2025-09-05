package br.com.alura.streaming.calculation;

import br.com.alura.streaming.models.film.Title;

public class Timecalculator {
    private int totalTime;

    public int getTotalTime() {
        return totalTime;
    }

    public void includes(Title title) {
        this.totalTime += title.getDurationInMinutes();
    }


}
