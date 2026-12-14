package funcionalidades;

/*
    Essa é uma interface das funções gerais que ambos o modificador e o preenchedor
    precisam ter para gerir as tarefas.

    Por enquanto está apenas com esses dois métodos.
*/

public interface EditorAgenda {

    void definirHorarioComDuracao(String nome, int dificuldade, int prioridade);
    void colocarHorariosTarefasCSV();
}
