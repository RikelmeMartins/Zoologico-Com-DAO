package br.com.zoologico.model;

public class Peixe extends Animais{
    public Peixe(String nome, String especie, String som) {
        super(nome, especie, som);
    }

    @Override
    public void emitirSom(String som) {
        super.emitirSom(som);
    }
}
