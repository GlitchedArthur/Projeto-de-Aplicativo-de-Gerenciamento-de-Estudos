package funcionalidades.reorganizador;

import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.GerenciadorCSV;
import funcionalidades.Semana;
import funcionalidades.preenchedor.Preenchedor;
import funcionalidades.sistemasPontos.SistemaPontos;

import java.util.ArrayList;

/*
    Cuida dos blocos que já passaram e o usuário não marcou como concluído.
    Dá pra reagendar (vai pro próximo espaço livre a partir de agora) ou remover.
*/

public class Reorganizador {

    private Reorganizador() {} // Só tem métodos estáticos.

    public static ArrayList<TarefaEstudo> getAtrasadas() {
        ArrayList<TarefaEstudo> atrasadas = new ArrayList<>();

        for (TarefaEstudo t : GerenciadorCSV.lerTarefas())
        {
            if (t.temHorario() && !t.isConcluido() && t.getInicio() + t.getDuracao() <= Semana.agora()) atrasadas.add(t);
        }
        return atrasadas;
    }

    // Move o bloco pro próximo espaço livre até sexta. Retorna false se não tiver espaço.
    public static boolean reagendar(TarefaEstudo atrasada) {
        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        TarefaEstudo bloco = GerenciadorCSV.acharBloco(tarefas, atrasada.getNome(), atrasada.getInicio());
        if (bloco == null) return false;

        ArrayList<Tarefa> ocupados = new ArrayList<>(GerenciadorCSV.lerFixos());
        ocupados.addAll(tarefas);
        ocupados.remove(bloco); // ele está saindo do lugar

        // Procura a partir da próxima hora. Começa pelo dia de hoje (ou segunda, se a semana nem começou).
        int diaInicial = Math.max(0, Math.min(Semana.dia(Semana.agora()), Semana.DIAS.length - 1));
        int novoInicio = Preenchedor.procurarEspaco(ocupados, bloco.getDuracao(), diaInicial, Semana.agora() + 1);
        if (novoInicio == -1) return false;

        bloco.setInicio(novoInicio);
        GerenciadorCSV.salvarTarefas(tarefas);
        GerenciadorCSV.carregarAgenda();
        return true;
    }

    public static void remover(TarefaEstudo atrasada) {
        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        tarefas.remove(GerenciadorCSV.acharBloco(tarefas, atrasada.getNome(), atrasada.getInicio()));

        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);
        GerenciadorCSV.carregarAgenda();
    }
}
