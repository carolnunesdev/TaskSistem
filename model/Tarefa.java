package model;

public class Tarefa {
    // Atributos da classe Tarefa
    public int id;
    public String descricao;
    public int prioridade;
    public boolean concluida;

    // Construtor da classe Tarefa - importantissimo que seja com this.
    public Tarefa(int id, String descricao, int prioridade, boolean concluida) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.concluida = concluida;
    }

    // declaração dos get (a fim de retomar os valores)
    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    // metodo toString para exibir as informações da tarefa de forma legível
    @Override
    public String toString() {
        return id + " - " + descricao + " | Prioridade: " + prioridade + " | Concluída: " + concluida;
    }
}
