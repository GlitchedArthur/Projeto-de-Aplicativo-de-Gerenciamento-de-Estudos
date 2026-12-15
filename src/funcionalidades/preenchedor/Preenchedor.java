package funcionalidades.preenchedor;

import classesBases.HorarioFixo;
import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.Config;
import dados.GerenciadorCSV;
import funcionalidades.EditorAgenda;
import funcionalidades.Semana;
import funcionalidades.sistemasPontos.SistemaPontos;

import java.util.ArrayList;
import java.util.Comparator;

/*
    Preenchimento automático, seguindo o IdeiaPreenchedor.txt:

    1. Cada tarefa cadastrada ganha um total de horas na semana e um tamanho de bloco.
       Os dois dependem da dificuldade, e o bloco respeita o máximo de horas seguidas.
       A rigidez aumenta ou diminui as horas, como diz o comentário do Config.
    2. A ordem é pela urgência (maior primeiro), depois prioridade, depois dificuldade.
    3. Cada bloco vai pro primeiro espaço livre, sem pegar horário fixo e deixando a pausa
       entre os estudos. Os blocos da mesma tarefa vão pra dias diferentes.
    4. Fragmentação: se o bloco não cabe em lugar nenhum, ele vai diminuindo até caber.
       Se a agenda for gerada no meio da semana, os horários que já passaram ficam de fora.
    5. No fim, o sistema de pontos dá os pontos de cada bloco e calcula a meta.

    Usa a interface EditorAgenda:
    - adicionarTarefa(): preenche a agenda com as tarefas cadastradas.
    - removerTarefa(): tira da agenda os blocos que ainda não foram feitos.
*/

public class Preenchedor implements EditorAgenda {

    // Matérias que não couberam inteiras. Dá pra mostrar pro usuário depois.
    private ArrayList<String> avisos = new ArrayList<>();

    @Override
    public void adicionarTarefa() {
        avisos.clear();

        // Se a semana da agenda já acabou e ninguém encerrou, encerra agora.
        if (Config.agendaPreenchida && Semana.agora() >= Semana.DIAS.length * 24)
        {
            GerenciadorCSV.encerrarSemana();
            Config.agendaPreenchida = false;
        }

        // Agenda nova: guarda qual semana ela é (no fim de semana já planeja a próxima).
        if (!Config.agendaPreenchida) GerenciadorCSV.salvarInicioSemana(Semana.segundaParaPlanejar());
        int aPartirDe = Math.max(0, Semana.agora() + 1); // nada no passado

        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        ArrayList<HorarioFixo> fixos = GerenciadorCSV.lerFixos();

        // Tira os blocos antigos que não foram feitos (os concluídos ficam).
        tarefas.removeIf(t -> t.temHorario() && !t.isConcluido());

        // Separa os cadastros e coloca na ordem: urgência, prioridade, dificuldade.
        ArrayList<TarefaEstudo> cadastros = new ArrayList<>();
        for (TarefaEstudo t : tarefas)
        {
            if (!t.temHorario()) cadastros.add(t);
        }
        cadastros.sort(Comparator.comparingInt(TarefaEstudo::getUrgencia)
                                 .thenComparingInt(TarefaEstudo::getPrioridade)
                                 .thenComparingInt(TarefaEstudo::getDificuldade)
                                 .reversed()); // reversed pra ficar do maior pro menor

        // Tudo que já ocupa horário numa lista só, pra procurar espaço livre.
        ArrayList<Tarefa> ocupados = new ArrayList<>(fixos);
        for (TarefaEstudo t : tarefas)
        {
            if (t.temHorario()) ocupados.add(t);
        }

        for (TarefaEstudo cadastro : cadastros)
        {
            int restante = horasNaSemana(cadastro) - horasJaFeitas(cadastro, tarefas);
            int dia = 0;

            while (restante > 0)
            {
                int tamanho = Math.min(restante, tamanhoDoBloco(cadastro));
                int inicio = procurarEspaco(ocupados, tamanho, dia, aPartirDe);

                // Fragmentação: não coube, então diminui o bloco.
                while (inicio == -1 && tamanho > 1)
                {
                    tamanho--;
                    inicio = procurarEspaco(ocupados, tamanho, dia, aPartirDe);
                }

                if (inicio == -1)
                {
                    avisos.add(cadastro.getNome() + ": faltaram " + restante + "h");
                    break;
                }

                TarefaEstudo bloco = new TarefaEstudo(cadastro.getNome(), cadastro.getDificuldade(), cadastro.getPrioridade());
                bloco.setInicio(inicio);
                bloco.setDuracao(tamanho);
                bloco.setPontos(SistemaPontos.calcularPontos(bloco));

                tarefas.add(bloco);
                ocupados.add(bloco);
                restante -= tamanho;

                dia = (Semana.dia(inicio) + 1) % Semana.DIAS.length; // próximo bloco tenta o dia seguinte
            }
        }

        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.calcularMeta(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);

        Config.agendaPreenchida = true;
        Config.salvarConfigCSV();

        GerenciadorCSV.carregarAgenda();
    }

    @Override
    public void removerTarefa() {
        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        tarefas.removeIf(t -> t.temHorario() && !t.isConcluido());

        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);
        GerenciadorCSV.carregarAgenda();
    }

    public ArrayList<String> getAvisos() {
        return avisos;
    }

    /*
        Procura o primeiro horário livre que caiba "duracao" horas, começando no dia "diaInicial"
        (depois da sexta volta pra segunda). Horários antes de "aPartirDe" são pulados, isso é
        usado pelo Reorganizador pra não colocar nada no passado.
        Retorna o inicio achado, ou -1 se não tiver espaço.
    */
    public static int procurarEspaco(ArrayList<Tarefa> ocupados, int duracao, int diaInicial, int aPartirDe) {
        for (int i = 0; i < Semana.DIAS.length; i++)
        {
            int dia = (diaInicial + i) % Semana.DIAS.length;

            for (int hora = Semana.HORA_MIN; hora + duracao <= Semana.HORA_MAX; hora++)
            {
                int inicio = Semana.juntar(dia, hora);
                if (inicio < aPartirDe) continue;

                if (Semana.estaLivre(ocupados, inicio, duracao, null) && !temEstudoPerto(ocupados, inicio, duracao)) return inicio;
            }
        }
        return -1;
    }

    // Vê se tem outro estudo colado nesse horário (dentro da pausa), pra não emendar uma matéria na outra.
    private static boolean temEstudoPerto(ArrayList<Tarefa> ocupados, int inicio, int duracao) {
        int pausa = Config.pausaPorMaterias;

        for (Tarefa t : ocupados)
        {
            if (t instanceof TarefaEstudo && Semana.bate(t, inicio - pausa, duracao + 2 * pausa)) return true;
        }
        return false;
    }

    // Horas na semana: Simples 2h, Fácil 3h, Mediano 4h, Difícil 5h, Extremo 6h.
    // Tranquilo tira 1h e Rígido põe 1h (no mínimo 1h).
    private int horasNaSemana(TarefaEstudo t) {
        return Math.max(1, t.getDificuldade() + 2 + (Config.rigidez - 1));
    }

    // Tamanho do bloco: Simples/Fácil 1h, Mediano/Difícil 2h, Extremo 3h,
    // sem passar do máximo de horas seguidas.
    private int tamanhoDoBloco(TarefaEstudo t) {
        return Math.max(1, Math.min(1 + t.getDificuldade() / 2, Config.maximoHorasSeguidas));
    }

    // Horas dos blocos dessa matéria que já foram concluídos.
    private int horasJaFeitas(TarefaEstudo cadastro, ArrayList<TarefaEstudo> tarefas) {
        int horas = 0;
        for (TarefaEstudo t : tarefas)
        {
            if (t.temHorario() && t.isConcluido() && t.getNome().equals(cadastro.getNome())) horas += t.getDuracao();
        }
        return horas;
    }
}
