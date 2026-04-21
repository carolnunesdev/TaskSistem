package service;

public class Main {
    public static void main(String[] args) {
        SistemaDeTarefas sistema = new SistemaDeTarefas();

        // Exemplo de uso
        sistema.addTarefa(new model.Tarefa(1, "Comprar leite", 2, false));
        sistema.addTarefa(new model.Tarefa(2, "Pagar contas", 1, false));
        sistema.addTarefa(new model.Tarefa(3, "Lavar o carro", 3, false));

        System.out.println("Todas as tarefas:");
        sistema.listarTarefas();

        System.out.println("\nTarefas pendentes:");
        sistema.listarPendentes();

        System.out.println("\nMarcando tarefa 2 como concluída...");
        sistema.marcarConcluida(2);

        System.out.println("\nTarefas pendentes após marcar a tarefa 2 como concluída:");
        sistema.listarPendentes();

        System.out.println("\nRemovendo tarefas concluídas...");
        sistema.removerConcluidas();

        System.out.println("\nTodas as tarefas após remover as concluídas:");
        sistema.listarTarefas();
    }
}