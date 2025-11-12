package br.com.zoologico.model;

public class Reptil extends Animais{
    public Reptil(String nome, String especie, String som) {
        super(nome, especie, som);
    }

    @Override
    public void emitirSom(String som) {
        super.emitirSom(som);
    }
}
