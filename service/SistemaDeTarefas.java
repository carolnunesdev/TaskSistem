package service;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

// IMPORT CORRETO (ajusta o pacote se precisar)
import model.Tarefa;

public class SistemaDeTarefas {

    Deque<Tarefa> fila = new ArrayDeque<>();
    Set<Integer> ids = new HashSet<>();

    // ✅ MÉTODO DE ADICIONAR (FALTAVA!)
    public void addTarefa(Tarefa tarefa) {
        if (!ids.contains(tarefa.getId())) {
            ids.add(tarefa.getId());

            if (tarefa.getPrioridade() == 1) {
                fila.addFirst(tarefa);
            } else {
                fila.addLast(tarefa);
            }

            System.out.println("Tarefa adicionada!");
        } else {
            System.out.println("ID já existe!");
        }
    }

    public void listarTarefas() {
        for (Tarefa t : fila) {
            System.out.println(t);
        }
    }

    public void listarPendentes() {
        for (Tarefa t : fila) {
            if (!t.isConcluida()) {
                System.out.println(t);
            }
        }
    }

    public void marcarConcluida(int id) {
        for (Tarefa t : fila) {
            if (t.getId() == id) {
                t.setConcluida(true);
            }
        }
    }

    public void removerConcluidas() {
        fila.removeIf(t -> t.isConcluida());
    }

    public void contarPendentes() {
        int contador = 0;

        for (Tarefa t : fila) {
            if (!t.isConcluida()) {
                contador++;
            }
        }

        System.out.println("Pendentes: " + contador);
    }
}
