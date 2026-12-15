package funcionalidades;

import classesBases.HorarioFixo;
import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.Config;
import dados.GerenciadorCSV;
import funcionalidades.reorganizador.Reorganizador;

/*
    Faz o que o verificarEstado() do Config descreve nos comentários: olha a agenda
    e o horário de agora e coloca o número certo no Config.estadoAtual.

    0 = Usuário não tem nada na agenda ainda.
    1 = Usuário está em um horário sem nada no cronograma.
    2 = Usuário está em um horário reservado (horário fixo ou compromisso).
    3 = Usuário está em um horário de estudo.
    4 = Tem estudo que já passou e não foi marcado como concluído.
*/

public class VerificadorEstado {

    private VerificadorEstado() {} // Só tem métodos estáticos.

    public static void verificar() {
        GerenciadorCSV.carregarAgenda();

        boolean temEstudo = false;
        Tarefa agora = null;

        for (Tarefa t : Agenda.agenda)
        {
            if (t instanceof TarefaEstudo) temEstudo = true;
            if (Semana.bate(t, Semana.agora(), 1)) agora = t;
        }

        if (!temEstudo) Config.estadoAtual = 0;
        else if (!Reorganizador.getAtrasadas().isEmpty()) Config.estadoAtual = 4;
        else if (agora instanceof TarefaEstudo) Config.estadoAtual = 3;
        else if (agora instanceof HorarioFixo) Config.estadoAtual = 2;
        else Config.estadoAtual = 1;

        Config.salvarConfigCSV();
    }
}
