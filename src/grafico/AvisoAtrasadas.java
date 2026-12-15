package grafico;

import classesBases.TarefaEstudo;
import funcionalidades.Semana;
import funcionalidades.reorganizador.Reorganizador;

import javax.swing.*;

/*
    Pergunta o que fazer com cada estudo que já passou e não foi marcado como concluído:
    reagendar, remover ou deixar como está.

    Como usar: AvisoAtrasadas.verificar(); (por exemplo, no App, quando o programa abre)
*/

public class AvisoAtrasadas {

    private AvisoAtrasadas() {} // Só tem métodos estáticos.

    public static void verificar() {
        String[] opcoes = {"Reagendar", "Remover", "Deixar assim"};

        for (TarefaEstudo t : Reorganizador.getAtrasadas())
        {
            int escolha = JOptionPane.showOptionDialog(null, "\"" + t.getNome() + "\" (" + Semana.texto(t) + ") não foi marcada como concluída.\nO que deseja fazer?",
                                                       "Tarefa atrasada", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            if (escolha == 0 && !Reorganizador.reagendar(t))
            {
                JOptionPane.showMessageDialog(null, "Não tem espaço livre até sexta para \"" + t.getNome() + "\".\nVocê pode remover ou liberar algum horário.");
            }
            else if (escolha == 1)
            {
                Reorganizador.remover(t);
            }
        }

        ExibidorAgenda.atualizar();
    }
}
