package br.com.zoologico.model;

public class Ave extends Animais{
    public Ave(String nome, String especie, String som) {
        super(nome, especie, som);
    }

    @Override
    public void emitirSom(String som) {
        super.emitirSom(som);
    }
}
