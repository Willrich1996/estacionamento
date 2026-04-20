package Controle;

import Model.Vaga;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorVagas {
    private List<Vaga> listaVagas;
    private final int TOTAL_VAGAS = 30; // O controle fica aqui!

    public GerenciadorVagas() {
        this.listaVagas = new ArrayList<>();
        // Inicializa as 30 vagas como livres
        for (int i = 1; i <= TOTAL_VAGAS; i++) {
            listaVagas.add(new Vaga(i));
        }
    }

    public void exibirVagasLivres() {
        long contagem = listaVagas.stream()
                .filter(v -> v.getStatus() == Vaga.statusVaga.LIVRE)
                .count();
        System.out.println("Vagas disponíveis: " + contagem + " de " + TOTAL_VAGAS);
    }
    public void ocuparVaga(int numeroVaga, String tipo, Long cpf) {
        for (Vaga v : listaVagas) {
            if (v.getId() == numeroVaga) {

                if (v.getStatus() == Vaga.statusVaga.LIVRE) {
                    v.ocuparVaga(tipo, cpf);
                    System.out.println("Sucesso!");
                } else {
                    System.out.println("Erro: Esta vaga já está " + v.getStatus());
                }
                return;
            }
        }
    }
}

