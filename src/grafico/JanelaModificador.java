package grafico;

import classesBases.TarefaEstudo;
import funcionalidades.Semana;
import funcionalidades.modificador.Modificador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaModificador extends JFrame implements ActionListener {

    private Modificador modificador = new Modificador();

    public JanelaModificador() {
        super("Modificar Agenda");
        this.setLayout(new FlowLayout());
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JComboBox<String> listaBlocos = new JComboBox<>();
        java.util.ArrayList<TarefaEstudo> blocos = Modificador.getBlocos();
        for (TarefaEstudo b : blocos) listaBlocos.addItem(b.getNome() + " (" + Semana.texto(b) + ")");
        listaBlocos.setPreferredSize(new Dimension(300, 28));
        this.add(listaBlocos);

        JComboBox<String> dias = new JComboBox<>(Semana.DIAS);
        JSpinner spinnerHora = new JSpinner(new SpinnerNumberModel(8, 0, 23, 1));
        JSpinner spinnerDuracao = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));

        JPanel areaCampos = new JPanel();
        areaCampos.add(new JLabel("Dia:"));
        areaCampos.add(dias);
        areaCampos.add(new JLabel("Hora:"));
        areaCampos.add(spinnerHora);
        areaCampos.add(new JLabel("Duração:"));
        areaCampos.add(spinnerDuracao);
        this.add(areaCampos);

        // Quando escolhe um bloco, os campos mostram o horário atual dele.
        listaBlocos.addActionListener(e -> {
            int i = listaBlocos.getSelectedIndex();
            if (i < 0) return;
            dias.setSelectedIndex(Semana.dia(blocos.get(i).getInicio()));
            spinnerHora.setValue(Semana.hora(blocos.get(i).getInicio()));
            spinnerDuracao.setValue(blocos.get(i).getDuracao());
        });
        if (!blocos.isEmpty()) listaBlocos.setSelectedIndex(0);

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.addActionListener(e -> {
            int i = listaBlocos.getSelectedIndex();
            if (i < 0) return;

            modificador.escolher(blocos.get(i), dias.getSelectedIndex(), (int) spinnerHora.getValue(), (int) spinnerDuracao.getValue());
            modificador.adicionarTarefa();

            if (modificador.getErro() != null)
            {
                JOptionPane.showMessageDialog(null, modificador.getErro(), "Não deu", JOptionPane.ERROR_MESSAGE);
                return;
            }
            ExibidorAgenda.atualizar();
            dispose();
        });
        this.add(botaoSalvar);

        JButton botaoRemover = new JButton("Remover bloco");
        botaoRemover.addActionListener(e -> {
            int i = listaBlocos.getSelectedIndex();
            if (i < 0) return;

            modificador.escolher(blocos.get(i), 0, 0, 0);
            modificador.removerTarefa();
            ExibidorAgenda.atualizar();
            dispose();
        });
        this.add(botaoRemover);

        if (blocos.isEmpty()) this.add(new JLabel("A agenda ainda não foi preenchida."));

        this.setSize(480, 200);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
