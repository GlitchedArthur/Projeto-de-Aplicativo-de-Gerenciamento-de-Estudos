package classesBases;

/*
    Horário reservado pelo usuário (aula, dormir, academia...).
    O preenchedor nunca coloca estudo em cima deles.

    Horário fixo não tem dificuldade nem prioridade, por isso vai 0 nos dois.
*/

public class HorarioFixo extends Tarefa {

    public HorarioFixo(String nome, int inicio, int duracao) {
        super(nome, 0, 0);
        this.inicio = inicio;
        this.duracao = duracao;
    }
}
