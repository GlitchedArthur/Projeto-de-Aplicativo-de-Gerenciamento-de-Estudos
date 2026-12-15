package grafico;

import classesBases.Tarefa;
import classesBases.TarefaEstudo;
import dados.Config;
import dados.GerenciadorCSV;
import funcionalidades.Agenda;
import funcionalidades.Semana;
import funcionalidades.sistemasPontos.SistemaPontos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/*
    Mostra a agenda dentro dos painéis de dia da JanelaPrincipal (agendaSeg, agendaTer...).
    Cada tarefa vira uma etiqueta com o horário e o nome, embaixo do título do dia.
    Clicar num bloco de estudo marca ele como concluído e soma os pontos.

    Como usar:
    - ExibidorAgenda.iniciar(janelaPrincipal) uma vez, no App;
    - ExibidorAgenda.atualizar() sempre que a agenda mudar.

    Outras telas (como a JanelaAgenda) podem pedir pra ser avisadas quando a agenda
    mudar, com ExibidorAgenda.quandoAtualizar(...). Assim as janelas de adicionar e
    remover, que já chamam atualizar(), funcionam com qualquer uma das duas telas.
*/

public class ExibidorAgenda {

    private static JanelaPrincipal janela;

    // As etiquetas que foram colocadas, pra poder tirar só elas (o título do dia fica).
    private static ArrayList<JLabel> etiquetas = new ArrayList<>();

    // O que tem que rodar quando a agenda mudar (ex: redesenhar a JanelaAgenda).
    private static ArrayList<Runnable> avisar = new ArrayList<>();

    private ExibidorAgenda() {} // Só tem métodos estáticos.

    public static void iniciar(JanelaPrincipal janelaPrincipal) {
        janela = janelaPrincipal;
        atualizar();
    }

    public static void quandoAtualizar(Runnable acao) {
        avisar.add(acao);
    }

    public static void atualizar() {
        for (Runnable acao : avisar) acao.run();

        if (janela == null) return;

        JPanel[] paineis = {janela.agendaSeg, janela.agendaTer, janela.agendaQua, janela.agendaQui, janela.agendaSex};

        // Tira as etiquetas antigas.
        for (JLabel e : etiquetas) e.getParent().remove(e);
        etiquetas.clear();

        // Coloca uma etiqueta pra cada tarefa, já em ordem de horário.
        GerenciadorCSV.carregarAgenda();
        for (Tarefa t : Agenda.agenda)
        {
            int dia = Semana.dia(t.getInicio());
            if (dia >= paineis.length) continue;

            JLabel etiqueta = criarEtiqueta(t);
            paineis[dia].add(etiqueta);
            etiquetas.add(etiqueta);
        }

        for (JPanel p : paineis)
        {
            p.revalidate();
            p.repaint();
        }
    }

    private static JLabel criarEtiqueta(Tarefa t) {
        int hora = Semana.hora(t.getInicio());
        JLabel etiqueta = new JLabel("<html><b>" + hora + "h - " + (hora + t.getDuracao()) + "h</b><br>" + t.getNome() + "</html>");

        etiqueta.setOpaque(true);
        etiqueta.setPreferredSize(new Dimension(138, 40)); // mesma largura do título do dia
        // Linha branca embaixo (separa uma etiqueta da outra) e um espaço do lado esquerdo do texto.
        etiqueta.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.WHITE),
                                                              BorderFactory.createEmptyBorder(0, 6, 0, 0)));
        etiqueta.setBackground(new Color(220, 220, 220)); // cinza = horário fixo

        if (t instanceof TarefaEstudo)
        {
            TarefaEstudo bloco = (TarefaEstudo) t;

            if (bloco.isConcluido())
            {
                etiqueta.setBackground(new Color(0, 155, 0));
                etiqueta.setForeground(Color.WHITE);
            }
            else
            {
                etiqueta.setBackground(new Color(170, 230, 170));
            }

            etiqueta.setToolTipText(bloco.getPontos() + " pontos. Clique para marcar como concluído.");
            etiqueta.setCursor(new Cursor(Cursor.HAND_CURSOR));
            etiqueta.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    marcarConcluido(bloco);
                }
            });
        }

        return etiqueta;
    }

    // Marca (ou desmarca) o bloco como concluído, salva e mostra a pontuação.
    public static void marcarConcluido(TarefaEstudo bloco) {
        String pergunta = bloco.isConcluido() ? "Desmarcar \"" + bloco.getNome() + "\" como concluído?"
                                              : "Você concluiu \"" + bloco.getNome() + "\"? (+" + bloco.getPontos() + " pontos)";

        if (JOptionPane.showConfirmDialog(null, pergunta, Semana.texto(bloco), JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;

        ArrayList<TarefaEstudo> tarefas = GerenciadorCSV.lerTarefas();
        TarefaEstudo salvo = GerenciadorCSV.acharBloco(tarefas, bloco.getNome(), bloco.getInicio());
        if (salvo == null) return;

        salvo.setConcluido(!salvo.isConcluido());
        GerenciadorCSV.salvarTarefas(tarefas);
        SistemaPontos.atualizarPontuacao(tarefas);

        JOptionPane.showMessageDialog(null, "Você tem " + Config.pontuacao + " de " + Config.metaPontos + " pontos da meta da semana.");
        atualizar();
    }
}
