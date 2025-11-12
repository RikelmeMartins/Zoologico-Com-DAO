package br.com.zoologico.exceptions;

public class ZoologicoException extends RuntimeException {
    public ZoologicoException(String ambienteNãoPodeSerNulo) {
        super("Erro no Zoologico!");
    }
}
