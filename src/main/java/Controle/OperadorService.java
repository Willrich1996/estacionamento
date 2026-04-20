package Controle;

import Model.Operador;

import java.util.List;

public class OperadorService {
    public void listarOperadores(List<Operador> todosOperadores, boolean filtrarPorAtivo) {
        System.out.println(filtrarPorAtivo ? "--- Ativos ---" : "--- Inativos ---");

        for (Operador op : todosOperadores) {
            if (op.isAtivo() == filtrarPorAtivo) {
                System.out.println("Nome: " + op.getNomeOperador() + " | CPF: " + op.getCpfOperador());
            }
        }
    }
}