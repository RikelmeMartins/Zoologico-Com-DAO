package br.com.zoologico.model;

public class Mamifero extends Animais{
    public Mamifero(String nome, String especie, String som) {
        super(nome, especie, som);
    }

    @Override
    public void emitirSom(String som) {
        super.emitirSom(som);
    }
}
