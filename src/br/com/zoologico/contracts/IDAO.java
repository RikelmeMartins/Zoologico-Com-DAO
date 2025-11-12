package br.com.zoologico.contracts;

import java.util.List;

public interface IDAO<T> {
    void criar(T obj) throws Exception;
    T ler(int id) throws Exception;
    void atualizar(T obj) throws Exception;
    void deletar(int id) throws Exception;
    List<T> listarTodos() throws Exception;
}
