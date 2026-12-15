package classesBases;

/*
    Tarefa de estudo, a que o usuário cadastra no "Adicionar Tarefa".

    Enquanto não tem horário (duracao = 0), ela é só o cadastro da matéria,
    do jeito que o AdicionadorTarefa salva no horarios.csv.

    Depois do preenchimento automático, a matéria vira um ou mais blocos com
    inicio e duracao. Cada bloco também é uma TarefaEstudo, com o mesmo nome.
*/

public class TarefaEstudo extends Tarefa {

    private boolean concluido;
    private int pontos;
    private int urgencia; // 0 a 4. Fica no urgencias.csv, porque o horarios.csv não tem essa coluna.

    public TarefaEstudo(String nome, int dificuldade, int prioridade) {
        super(nome, dificuldade, prioridade);
    }

    // Cadastro = sem horário. Bloco na agenda = com horário.
    public boolean temHorario() {
        return inicio != -1;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public int getPontos() {
        return pontos;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public int getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(int urgencia) {
        this.urgencia = urgencia;
    }
}
