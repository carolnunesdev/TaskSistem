public class Tarefa {
    public int id;
    public String descricao;
    public int prioridade;
    public boolean concluida;

    public Tarefa(int id, String descricao, int prioridade, boolean concluida) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.concluida = concluida;
    }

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

    @Override

    public String toString() {
        return id + " - " + descricao + " | Prioridade: " + prioridade + " | Concluída: " + concluida;

    }
}
