package br.com.zoologico.controllers;

import br.com.zoologico.DAO.AmbienteDAO;
import br.com.zoologico.contracts.IController;
import br.com.zoologico.exceptions.AmbienteException;
import br.com.zoologico.model.Ambiente;

import java.util.List;

public class AmbienteController implements IController<Ambiente> {

    private AmbienteDAO dao = new AmbienteDAO();

    @Override
    public void adicionar(Ambiente ambiente) throws AmbienteException {
        dao.criar(ambiente);
    }
    @Override
    public Ambiente buscar(int id) throws AmbienteException {
        return dao.ler(id);
    }
    @Override
    public void editar(Ambiente ambiente) throws AmbienteException {
        dao.atualizar(ambiente);
    }
    @Override
    public void remover(int id) throws AmbienteException {
        dao.deletar(id);
    }
    @Override
    public List<Ambiente> listar() throws AmbienteException {
        return dao.listarTodos();
    }
}
