package br.com.zoologico.contracts;

import java.util.List;

public interface IController<T> {
    void adicionar(T obj) throws Exception;
    T buscar(int id) throws Exception;
    void editar(T obj) throws Exception;
    void remover(int id) throws Exception;
    List<T> listar() throws Exception;
}
