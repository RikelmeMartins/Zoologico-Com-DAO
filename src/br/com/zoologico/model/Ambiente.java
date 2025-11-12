package br.com.zoologico.model;

import br.com.zoologico.exceptions.AmbienteException;

import java.util.ArrayList;
import java.util.List;

public class Ambiente{

    private int id;
    private String tipoAmbiente;
    private int capacidade;
    private List<Animais> listaAimais;

    public Ambiente(int id, int capacidade, String tipoAmbiente) {
        this.id = id;
        this.tipoAmbiente = tipoAmbiente;
        this.capacidade = capacidade;
        this.listaAimais = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipoAmbiente() {
        return tipoAmbiente;
    }

    public void setTipoAmbiente(String tipoAmbiente){ this.tipoAmbiente = tipoAmbiente; }

    public List<Animais> getListaAimais() {
        return listaAimais;
    }

    public void setListaAimais(List<Animais> listaAimais) { this.listaAimais = listaAimais; }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public void adicionarAnimal(Animais animal) throws AmbienteException {
        if (listaAimais.size() >= capacidade) {
            throw new AmbienteException("Capacidade máxima atingida para o ambiente " + tipoAmbiente);
        }
        listaAimais.add(animal);
    }
}
