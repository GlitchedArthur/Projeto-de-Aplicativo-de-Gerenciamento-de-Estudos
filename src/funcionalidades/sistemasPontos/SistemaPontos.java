package funcionalidades.sistemasPontos;

import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.Config;

import java.util.ArrayList;

/*
    Sistema de pontos (ideiaSistemaPontuação.txt):
    - Dá os pontos de cada bloco pela duração, dificuldade e prioridade.
      A dificuldade vale mais que a prioridade, como diz o IdeiaPreenchedor.
    - Calcula a meta da semana, que depende da rigidez.
    - Soma os pontos dos blocos concluídos (a pontuação do usuário).

    Os valores ficam no Config.pontuacao e Config.metaPontos.
*/

public class SistemaPontos {

    private SistemaPontos() {} // Só tem métodos estáticos.

    // Ex: bloco de 2h, Difícil (3) e prioridade Alta (3): 2 * (10 + 15 + 6) = 62 pontos
    public static int calcularPontos(Tarefa t) {
        return t.getDuracao() * (10 + 5 * t.getDificuldade() + 2 * t.getPrioridade());
    }

    // A meta é uma parte dos pontos da semana: Tranquilo 60%, Normal 75%, Rígido 90%.
    public static void calcularMeta(ArrayList<TarefaEstudo> tarefas) {
        double[] porcentagem = {0.6, 0.75, 0.9};

        int total = 0;
        for (TarefaEstudo t : tarefas)
        {
            if (t.temHorario()) total += t.getPontos();
        }

        Config.metaPontos = (int) Math.round(total * porcentagem[Config.rigidez]);
        Config.salvarConfigCSV();
    }

    public static void atualizarPontuacao(ArrayList<TarefaEstudo> tarefas) {
        int pontos = 0;
        for (TarefaEstudo t : tarefas)
        {
            if (t.temHorario() && t.isConcluido()) pontos += t.getPontos();
        }

        Config.pontuacao = pontos;
        Config.salvarConfigCSV();
    }

    public static boolean metaBatida() {
        return Config.metaPontos > 0 && Config.pontuacao >= Config.metaPontos;
    }
}
