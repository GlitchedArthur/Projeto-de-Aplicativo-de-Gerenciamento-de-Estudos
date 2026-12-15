package classesBases;

public abstract class Tarefa {

    protected String nome;
    protected int dificuldade;
    protected int prioridade;
    protected int inicio;
    protected int duracao;

    public Tarefa(String nome, int dificuldade, int prioridade) {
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

    public int getInicio() {
        return inicio;
    }

    public int getDuracao() {
        return duracao;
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

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
}
