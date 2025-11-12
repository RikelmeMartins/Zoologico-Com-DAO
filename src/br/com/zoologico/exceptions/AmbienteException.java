package br.com.zoologico.exceptions;

public class AmbienteException extends RuntimeException {
    public AmbienteException(String s) {
        super("Erro no ambiente!");
    }
}
