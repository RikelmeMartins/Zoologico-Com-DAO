package br.com.zoologico.model;

import br.com.zoologico.exceptions.ZoologicoException;

import java.util.ArrayList;
import java.util.List;

public class Zoologico {

    private int id;
    private String nome;
    private List<Ambiente> listaAmbientes;
    private String rua;
    private String cep;
    private String numero;

    public Zoologico(int id, String nome, String rua, String cep, String numero){
        this.id = id;
        this.nome = nome;
        this.rua = rua;
        this.cep = cep;
        this.numero = numero;
        this.listaAmbientes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public List<Ambiente> getListaAmbientes() {
        return listaAmbientes;
    }
    public void setListaAmbientes(List<Ambiente> listaAmbientes) { this.listaAmbientes = listaAmbientes ;}

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) { this.cep = cep; }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {this.rua = rua;}

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) { this.numero = numero; }

    public void adicionarAmbiente(Ambiente ambiente) throws ZoologicoException {
        if (ambiente == null) {
            throw new ZoologicoException("Ambiente não pode ser nulo");
        }
        listaAmbientes.add(ambiente);
    }
}
