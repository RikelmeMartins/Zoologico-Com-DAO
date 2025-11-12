package br.com.zoologico.model;

import br.com.zoologico.contracts.IAnimal;

public abstract class Animais implements IAnimal {

    private String nome;
    private String especie;
    private String som;


   public Animais(String nome, String especie, String som) {
        this.nome = nome;
        this.especie = especie;
        this.som = som;
   }

    public String getNome(){return nome;}

    public void setNome(String nome){this.nome = nome;}

    public String getSom(){return som;}

    public void setSom(String som){this.som = som;}

    public String getEspecie(){return especie;}

    public void setEspecie(String especie){this.especie = especie;}

    @Override
    public void emitirSom(String som) {}

}
