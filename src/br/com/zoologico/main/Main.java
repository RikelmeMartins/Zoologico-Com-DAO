package br.com.zoologico.main;

import br.com.zoologico.controllers.AmbienteController;
import br.com.zoologico.controllers.ZoologicoController;
import br.com.zoologico.exceptions.AmbienteException;
import br.com.zoologico.model.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            ZoologicoController zooController = new ZoologicoController();
            AmbienteController ambienteController = new AmbienteController();

            Zoologico zoo = new Zoologico(1, "Zoológico Central", "Rua Fafic", "58815000", "12");
            zooController.adicionar(zoo);
            System.out.printf("Zoológico criado: %s\n", zoo.getNome());
            System.out.println(" ");

            Ambiente savana = new Ambiente(1, 3, "Savana");
            Ambiente aquario = new Ambiente(2,2, "Aquário");
            ambienteController.adicionar(savana);
            ambienteController.adicionar(aquario);
            System.out.printf("Ambientes criados: %s (Capacidade %d) e %s (Capacidade %d)\n",
            savana.getTipoAmbiente(), savana.getCapacidade(), aquario.getTipoAmbiente(), aquario.getCapacidade());

            zoo.adicionarAmbiente(savana);
            zoo.adicionarAmbiente(aquario);
            System.out.println("Ambientes adicionados ao zoológico.");
            System.out.println(" ");

            Animais leao = new Mamifero("Leão", "Felino", "");
            Animais elefante = new Mamifero("Elefante", "Proboscídeo", "");
            Animais zebra = new Mamifero("Zebra", "Equídeo", "");
            Animais tubarao = new Peixe("Tubarão", "Selachimorpha", "");
            Animais peixePalhaco = new Peixe("Peixe-Palhaço", "Perciformes", "");

            savana.adicionarAnimal(leao);
            savana.adicionarAnimal(elefante);
            savana.adicionarAnimal(zebra);
            System.out.printf("Animais adicionados à Savana: %s, %s, %s\n", leao.getNome(), elefante.getNome(), zebra.getNome());
            aquario.adicionarAnimal(tubarao);
            aquario.adicionarAnimal(peixePalhaco);
            System.out.printf("Animais adicionados ao Aquário: %s, %s\n", tubarao.getNome(), peixePalhaco.getNome());

            // Teste de exceção
            try {
                Animais leaoExtra = new Mamifero("Leão Extra","Felino", "");
                savana.adicionarAnimal(leaoExtra);
            } catch (AmbienteException e) {
                System.err.println("Erro ao adicionar animal: " + e.getMessage());
            }

            System.out.println(" ");
            List<Zoologico> zoologicos = zooController.listar();
            System.out.println("Zoológicos listados:");
            for (Zoologico z : zoologicos) {
                System.out.printf("%s no ceo %s, na rua %s, no numero %s\n",z.getNome(), z.getCep(), z.getRua(), z.getNumero());
            }

            System.out.println(" ");
            List<Ambiente> ambientes = ambienteController.listar();
            System.out.println("Ambientes listados:");
            for (Ambiente a : ambientes) {
                System.out.printf("%s com capacidade %d (Total de animais: %s)\n", a.getTipoAmbiente(), a.getCapacidade(), a.getListaAimais().size());
                for (Animais animal : a.getListaAimais()) {
                    System.out.printf("%s (Especie: %s)\n",animal.getNome(), animal.getEspecie());
                    animal.emitirSom("");
                }
            }

            System.out.println(" ");
            Zoologico zooBuscado = zooController.buscar(1);
            zooBuscado.setNome("Zoológico Atualizado");
            zooController.editar(zooBuscado);
            System.out.printf("Zoológico editado para: %s\n", zooBuscado.getNome());

            System.out.println(" ");
            ambienteController.remover(2);
            System.out.println("Ambiente Aquário removido.");

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }
}
