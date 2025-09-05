package br.com.alura.streaming.exception;

public class ErroDeConversaoDeAnoException extends RuntimeException {
    private String mensage;

    public ErroDeConversaoDeAnoException(String nãoConseguiConverterOAno) {
        this.mensage = mensage;


    }

    @Override
    public String getMessage() {
        return this.mensage;
    }
}
