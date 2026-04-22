package service;

import java.util.Scanner;

import model.Tarefa;

public class Main {
    public static void main(String[] args) {
        SistemaDeTarefas sistema = new SistemaDeTarefas();
        Scanner sc = new Scanner(System.in);

        System.out.println(" Controle de Tarefas - Bem-vindo! ");

        do {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Listar Pendentes");
            System.out.println("4. Marcar Concluída");
            System.out.println("5. Remover Concluídas");
            System.out.println("6. Contar Pendentes");
            System.out.println("0. Sair");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    int id;

                    while (true) {
                        System.out.println("Digite o ID:");

                        if (!sc.hasNextInt()) {
                            System.out.println("Digite um número válido:");
                            sc.next();
                            continue;
                        }

                        id = sc.nextInt();

                        if (sistema.ids.contains(id)) {
                            System.out.println("ID já existe! Tente outro.");
                        } else {
                            break;
                        }
                    }

                    sc.nextLine(); // limpar buffer

                    System.out.println("Digite a descrição:");
                    String descricao = sc.nextLine();

                    System.out.println("Prioridade (1 = alta, 2 = normal):");
                    int prioridade = sc.nextInt();

                    Tarefa t = new Tarefa(id, descricao, prioridade, false);
                    sistema.addTarefa(t);

                    break;
                case 2:
                    System.out.println("----- Tarefas -----");
                    sistema.listarTarefas();
                    System.out.println("-------------------");
                    break;
                case 3:
                    System.out.println("----- Tarefas Pendentes -----");
                    sistema.listarPendentes();
                    System.out.println("-------------------");
                    break;
                case 4:
                    System.out.println("Digite o ID da tarefa a marcar como concluída:");
                    System.out.println("\n -> caso nescessário listar as tarefas para verificar os IDs ( opção 2 )");
                    System.out.println("\n ID: ");
                    sistema.marcarConcluida(sc.nextInt());
                    System.out.println("Tarefa marcada como concluída!");

                    break;
                case 5:
                    sistema.removerConcluidas();
                    System.out.println("Tarefas concluídas removidas!");
                    break;
                case 6:
                    sistema.contarPendentes();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (true);
    }
}
