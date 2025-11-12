package br.com.zoologico.controllers;

import br.com.zoologico.DAO.ZoologicoDAO;
import br.com.zoologico.contracts.IController;
import br.com.zoologico.exceptions.ZoologicoException;
import br.com.zoologico.model.Zoologico;

import java.util.List;

public class ZoologicoController implements IController<Zoologico> {

    private ZoologicoDAO dao = new ZoologicoDAO();

    @Override
    public void adicionar(Zoologico zoologico) throws ZoologicoException {
        dao.criar(zoologico);
    }

    @Override
    public Zoologico buscar(int id) throws ZoologicoException {
        return dao.ler(id);
    }

    @Override
    public void editar(Zoologico zoologico) throws ZoologicoException {
        dao.atualizar(zoologico);
    }

    @Override
    public void remover(int id) throws ZoologicoException {
        dao.deletar(id);
    }

    @Override
    public List<Zoologico> listar() throws ZoologicoException {
        return dao.listarTodos();
    }
}
