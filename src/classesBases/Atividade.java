package classesBases;

public abstract class Atividade {

    protected String nome;
    protected int dificuldade;
    protected int prioridade;

    public Atividade(String nome, int dificuldade, int prioridade) {
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.prioridade = prioridade;
    }

    public String getNome() {
        return nome;
    }

    public int getDificuldade() {
        return dificuldade;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDificuldade(int dificuldade) {
        this.dificuldade = dificuldade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }
}
