package br.com.zoologico.model;

public class Anfibio extends Animais{

    public Anfibio(String nome, String especie, String som) {
        super(nome, especie, som);
    }

    @Override
    public void emitirSom(String som) {
        super.emitirSom(som);
    }
}
