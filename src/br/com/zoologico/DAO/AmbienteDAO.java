package br.com.zoologico.DAO;

import br.com.zoologico.contracts.IDAO;
import br.com.zoologico.exceptions.AmbienteException;
import br.com.zoologico.model.Ambiente;

import java.util.ArrayList;
import java.util.List;

public class AmbienteDAO implements IDAO<Ambiente> {

    private List<Ambiente> ambientes = new ArrayList<>();

    @Override
    public void criar(Ambiente ambiente) throws AmbienteException {
        if (ambiente == null) {
            throw new AmbienteException("Ambiente não pode ser nulo");
        }
        ambientes.add(ambiente);
    }

    @Override
    public Ambiente ler(int id) throws AmbienteException {
        for (Ambiente a : ambientes) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new AmbienteException("Ambiente com ID " + id + " não encontrado");
    }

    @Override
    public void atualizar(Ambiente ambiente) throws AmbienteException {
        for (int i = 0; i < ambientes.size(); i++) {
            if (ambientes.get(i).getId() == ambiente.getId()) {
                ambientes.set(i, ambiente);
                return;
            }
        }
        throw new AmbienteException("Ambiente com ID " + ambiente.getId() + " não encontrado para atualização");
    }


    @Override
    public void deletar(int id) throws AmbienteException {
        Ambiente remover = null;
        for (Ambiente a : ambientes) {
            if (a.getId() == id) {
                remover = a;
                break;
            }
        }
        if (remover != null) {
            ambientes.remove(remover);
        } else {
            throw new AmbienteException("Ambiente com ID " + id + " não encontrado para exclusão");
        }
    }

    @Override
    public List<Ambiente> listarTodos() throws AmbienteException {
        return new ArrayList<>(ambientes);
    }
}
