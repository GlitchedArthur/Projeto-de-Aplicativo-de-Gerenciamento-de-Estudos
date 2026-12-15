package grafico;

import funcionalidades.Semana;

import javax.swing.*;
import javax.swing.text.DefaultFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AdicionadorFixo extends JFrame implements ActionListener {

    public AdicionadorFixo() {
        super("Adicionar Horário Fixo");

        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        JLabel titulo = new JLabel("Adicione as informações do horário");
        titulo.setFont(new Font("Comic Sans", Font.BOLD, 30));
        titulo.setForeground(new Color(0, 205, 0));
        this.add(titulo);

        // Area de inserir o nome do horário
        JPanel areaNome = new JPanel();
        areaNome.setPreferredSize(new Dimension(550, 50));
        JLabel textoNome = new JLabel("Nome do horário:");
        textoNome.setFont(new Font("Comic Sans", Font.BOLD, 20));
        JTextField fieldNome = new JTextField(22);
        areaNome.add(textoNome);
        areaNome.add(fieldNome);
        this.add(areaNome);

        // Area de inserir o dia da tarefa.
        JPanel areaDia = new JPanel();
        areaDia.setPreferredSize(new Dimension(550, 50));
        JLabel textoDia = new JLabel("Dia:");
        textoDia.setFont(new Font("Comic Sans", Font.BOLD, 22));
        JComboBox<String> dias = new JComboBox<>();
        dias.addItem("Segunda");
        dias.addItem("Terça");
        dias.addItem("Quarta");
        dias.addItem("Quinta");
        dias.addItem("Sexta");
        areaDia.add(textoDia);
        areaDia.add(dias);
        this.add(areaDia);

        // Area de inserir a hora de inicio.
        JPanel areaInicio = new JPanel();
        areaInicio.setPreferredSize(new Dimension(550, 50));
        JLabel textoInicio = new JLabel("Hora de início:");
        textoInicio.setFont(new Font("Comic Sans", Font.BOLD, 22));

        // Esse JSpinner também bloqueia valores inválidos.
        JSpinner spinnerInicio = new JSpinner(new SpinnerNumberModel(8, 8, 22, 1));
        JFormattedTextField editorSpinnerInicio = ((JSpinner.DefaultEditor) spinnerInicio.getEditor()).getTextField();
        DefaultFormatter formatterSpinnerInicio = (DefaultFormatter) editorSpinnerInicio.getFormatter();
        formatterSpinnerInicio.setAllowsInvalid(false);

        areaInicio.add(textoInicio);
        areaInicio.add(spinnerInicio);
        this.add(areaInicio);

        // Area de adicionar a duração do horário
        JPanel areaDuracao = new JPanel();
        areaDuracao.setPreferredSize(new Dimension(450, 50));
        JLabel textoDuracao = new JLabel("Duração do horário:");
        textoDuracao.setFont(new Font("Comic Sans", Font.BOLD, 22));
        JTextField fieldDuracao = new JTextField(3);
        areaDuracao.add(textoDuracao);
        areaDuracao.add(fieldDuracao);
        this.add(areaDuracao);

        // Botão de registrar o horário.
        JButton botaoRegistrarFixo = new JButton("Registrar");
        botaoRegistrarFixo.setFont(new Font("Comic Sans", Font.BOLD, 14));
        this.add(botaoRegistrarFixo);
        botaoRegistrarFixo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (fieldNome.getText().isEmpty())
                {
                    JOptionPane.showMessageDialog(null, "Insira o nome do horário.", "Horário sem Nome", JOptionPane.ERROR_MESSAGE);
                }

                int inicio = (int) spinnerInicio.getValue() + (24 * dias.getSelectedIndex());

                try
                {
                    Integer.parseInt(fieldDuracao.getText());
                }
                catch (NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(null, "Insira uma duração válida.", "Duração Inválida", JOptionPane.ERROR_MESSAGE);
                }

                try (BufferedWriter escritorFixo = new BufferedWriter(new FileWriter("src/dados/horariosfixos.csv", true)))
                {
                    escritorFixo.write(String.join(",", fieldNome.getText(), "false", fieldDuracao.getText(), Integer.toString(inicio), "0"));
                    escritorFixo.newLine();
                }
                catch (IOException ex)
                {
                    JOptionPane.showMessageDialog(null, "Houve um erro ao de escritura do horário fixo e os dados não foram salvos.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro", JOptionPane.ERROR_MESSAGE);
                }

                ExibidorAgenda.atualizar();
                dispose();
            }
        });

        this.setSize(550,350);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
