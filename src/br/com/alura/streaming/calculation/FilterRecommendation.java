package br.com.alura.streaming.calculation;

public class FilterRecommendation {


    public void filter(Classification classification) {
        if (classification.getClassify() >= 4) {
            System.out.println("Está entre os preferidos do momento");
        } else if ( classification.getClassify() >= 2) {
            System.out.println("está bem classificado");

        } else {
            System.out.println("Coloque na sua lista");
        }

    }
}
