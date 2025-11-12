package br.com.zoologico.DAO;

import br.com.zoologico.contracts.IDAO;
import br.com.zoologico.exceptions.ZoologicoException;
import br.com.zoologico.model.Zoologico;

import java.util.ArrayList;
import java.util.List;

public class ZoologicoDAO implements IDAO<Zoologico> {

    private List<Zoologico> zoologicos = new ArrayList<>();

    @Override
    public void criar(Zoologico zoologico) throws ZoologicoException {
        if (zoologico == null) {
            throw new ZoologicoException("Zoológico não pode ser nulo");
        }
        zoologicos.add(zoologico);
    }

    @Override
    public Zoologico ler(int id) throws ZoologicoException {
        for (Zoologico z : zoologicos) {
            if (z.getId() == id) {
                return z;
            }
        }
        throw new ZoologicoException("Zoológico com ID " + id + " não encontrado");
    }

    @Override
    public void atualizar(Zoologico zoologico) throws ZoologicoException {
        for (int i = 0; i < zoologicos.size(); i++) {
            if (zoologicos.get(i).getId() == zoologico.getId()) {
                zoologicos.set(i, zoologico);
                return;
            }
        }
        throw new ZoologicoException("Zoológico com ID " + zoologico.getId() + " não encontrado para atualização");
    }


    @Override
    public void deletar(int id) throws ZoologicoException {
        Zoologico remover = null;
        for (Zoologico z : zoologicos) {
            if (z.getId() == id) {
                remover = z;
                break;
            }
        }
        if (remover != null) {
            zoologicos.remove(remover);
        } else {
            throw new ZoologicoException("Zoológico com ID " + id + " não encontrado para exclusão");
        }
    }

    @Override
    public List<Zoologico> listarTodos() throws ZoologicoException {
        return new ArrayList<>(zoologicos);
    }
}
