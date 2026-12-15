package funcionalidades.modificador;

import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.GerenciadorCSV;
import funcionalidades.EditorAgenda;
import funcionalidades.Semana;
import funcionalidades.sistemasPontos.SistemaPontos;

import java.util.ArrayList;
import java.util.Comparator;

/*
    Mudanças que o próprio usuário faz na agenda (ideiaModificador.txt):
    mudar o horário e o tamanho de um bloco, ou tirar ele. Os pontos são recalculados.

    Como os métodos da interface EditorAgenda não têm parâmetros, primeiro se escolhe
    o bloco e o novo horário com escolher(...), e depois chama:
    - adicionarTarefa(): coloca o bloco no novo horário;
    - removerTarefa(): tira o bloco da agenda.

    Se não der pra mudar, getErro() diz o motivo (se deu certo, fica null).
*/

public class Modificador implements EditorAgenda {

    // O bloco é identificado pelo nome e pelo início antigo.
    private String nomeBloco;
    private int inicioAntigo;

    private int novoInicio;
    private int novaDuracao;
    private String erro;

    // Os blocos de estudo que estão na agenda, em ordem de horário.
    public static ArrayList<TarefaEstudo> getBlocos() {
        ArrayList<TarefaEstudo> blocos = new ArrayList<>();
        for (TarefaEstudo t : GerenciadorCSV.lerTarefas())
        {
            if (t.temHorario()) blocos.add(t);
        }
        blocos.sort(Comparator.comparingInt(Tarefa::getInicio));
        return blocos;
    }

    public void escolher(TarefaEstudo bloco, int novoDia, int novaHora, int novaDuracao) {
        this.nomeBloco = bloco.getNome();
        this.inicioAntigo = bloco.getInicio();
        this.novoInicio = Semana.juntar(novoDia, novaHora);
        this.novaDuracao = novaDuracao;
    }

    @Override
    public void adicionarTarefa() {
        erro = null;

        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        TarefaEstudo bloco = GerenciadorCSV.acharBloco(tarefas, nomeBloco, inicioAntigo);

        if (bloco == null)
        {
            erro = "Escolha um bloco primeiro.";
            return;
        }
        if (Semana.hora(novoInicio) + novaDuracao > 24)
        {
            erro = "O bloco não pode passar da meia-noite.";
            return;
        }

        // Tudo que ocupa horário, menos o próprio bloco (ele está saindo do lugar).
        ArrayList<Tarefa> ocupados = new ArrayList<>(GerenciadorCSV.lerFixos());
        ocupados.addAll(tarefas);

        if (!Semana.estaLivre(ocupados, novoInicio, novaDuracao, bloco))
        {
            erro = "O novo horário já está ocupado.";
            return;
        }

        bloco.setInicio(novoInicio);
        bloco.setDuracao(novaDuracao);
        bloco.setPontos(SistemaPontos.calcularPontos(bloco)); // os pontos dependem da duração

        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);
        GerenciadorCSV.carregarAgenda();
    }

    @Override
    public void removerTarefa() {
        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        tarefas.remove(GerenciadorCSV.acharBloco(tarefas, nomeBloco, inicioAntigo));

        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);
        GerenciadorCSV.carregarAgenda();
    }

    public String getErro() {
        return erro;
    }
}
