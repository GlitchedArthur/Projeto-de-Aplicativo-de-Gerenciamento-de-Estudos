package grafico;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/*
    IMCOMPLETO: PRECISA DE UMA FUNÇÃO QUE ADICIONE A TAREFA AO CSV.
*/

public class AdicionadorTarefa extends JFrame implements ActionListener {

    public AdicionadorTarefa() {
        super("Adicionar Tarefa");

        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        JLabel titulo = new JLabel("Adicione as informações da tarefa");
        titulo.setFont(new Font("Comic Sans", Font.BOLD, 30));
        titulo.setForeground(new Color(0, 205, 0));
        this.add(titulo);

        // Area de inserir o nome da tarefa
        JPanel areaNome = new JPanel();
        areaNome.setPreferredSize(new Dimension(550, 50));
        JLabel textoNome = new JLabel("Nome da Tarefa:");
        textoNome.setFont(new Font("Comic Sans", Font.BOLD, 20));
        JTextField fieldNome = new JTextField(22);
        areaNome.add(textoNome);
        areaNome.add(fieldNome);
        this.add(areaNome);

        // Area de inserir a dificuldade
        JPanel areaDificuldade = new JPanel();
        areaDificuldade.setPreferredSize(new Dimension(550, 80));
        JLabel textoDificuldade = new JLabel("                             Nível de dificuldade:                             ");
        textoDificuldade.setFont(new Font("Comic Sans", Font.BOLD, 22));
        JRadioButton dificuldade0 = new JRadioButton("Simples");
        JRadioButton dificuldade1 = new JRadioButton("Fácil");
        JRadioButton dificuldade2 = new JRadioButton("Mediano");
        JRadioButton dificuldade3 = new JRadioButton("Dificil");
        JRadioButton dificuldade4 = new JRadioButton("Extremo");

        dificuldade2.setSelected(true);

        ButtonGroup dificuldades = new ButtonGroup();
        dificuldades.add(dificuldade0);
        dificuldades.add(dificuldade1);
        dificuldades.add(dificuldade2);
        dificuldades.add(dificuldade3);
        dificuldades.add(dificuldade4);

        areaDificuldade.add(textoDificuldade);
        areaDificuldade.add(dificuldade0);
        areaDificuldade.add(dificuldade1);
        areaDificuldade.add(dificuldade2);
        areaDificuldade.add(dificuldade3);
        areaDificuldade.add(dificuldade4);
        this.add(areaDificuldade);

        // Area de inserir a prioridade.
        JPanel areaPrioridade = new JPanel();
        areaPrioridade.setPreferredSize(new Dimension(550, 80));
        JLabel textoPrioridade = new JLabel("                             Nível de prioridade:                             ");
        textoPrioridade.setFont(new Font("Comic Sans", Font.BOLD, 22));
        JRadioButton prioridade0 = new JRadioButton("Mínima");
        JRadioButton prioridade1 = new JRadioButton("Baixa");
        JRadioButton prioridade2 = new JRadioButton("Média");
        JRadioButton prioridade3 = new JRadioButton("Alta");
        JRadioButton prioridade4 = new JRadioButton("Total");

        prioridade2.setSelected(true);

        ButtonGroup prioridades = new ButtonGroup();
        prioridades.add(prioridade0);
        prioridades.add(prioridade1);
        prioridades.add(prioridade2);
        prioridades.add(prioridade3);
        prioridades.add(prioridade4);

        areaPrioridade.add(textoPrioridade);
        areaPrioridade.add(prioridade0);
        areaPrioridade.add(prioridade1);
        areaPrioridade.add(prioridade2);
        areaPrioridade.add(prioridade3);
        areaPrioridade.add(prioridade4);
        this.add(areaPrioridade);

        // Botão que registra a tarefa.
        JButton botaoRegistrarTarefa = new JButton("Registrar");
        botaoRegistrarTarefa.setFont(new Font("Comic Sans", Font.BOLD, 14));
        this.add(botaoRegistrarTarefa);
        botaoRegistrarTarefa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (fieldNome.getText().isEmpty())
                {
                    JOptionPane.showMessageDialog(null, "Insira o nome da Tarefa.", "Tarefa sem Nome", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int dificuldade;
                int prioridade;

                if (dificuldade0.isSelected()) dificuldade = 0;
                else if (dificuldade1.isSelected()) dificuldade = 1;
                else if (dificuldade2.isSelected()) dificuldade = 2;
                else if (dificuldade3.isSelected()) dificuldade = 3;
                else dificuldade = 4;

                if (prioridade0.isSelected()) prioridade = 0;
                else if (prioridade1.isSelected()) prioridade = 1;
                else if (prioridade2.isSelected()) prioridade = 2;
                else if (prioridade3.isSelected()) prioridade = 3;
                else prioridade = 4;

                try (BufferedWriter escritorTarefa = new BufferedWriter(new FileWriter("src/dados/horarios.csv", true)))
                {
                    escritorTarefa.write(String.join(",", fieldNome.getText(), Integer.toString(dificuldade), Integer.toString(prioridade), "false", "-1", "-1", "-1", "0"));
                    escritorTarefa.newLine();
                }
                catch (IOException ex)
                {
                    JOptionPane.showMessageDialog(null, "Houve um erro ao de escritura da tarefa e os dados não foram salvos.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro", JOptionPane.ERROR_MESSAGE);
                }

                // As tarefas só são registradas na Agenda com horário após o preenchimento automático.
                // Não é necessário função para coloca-los na Agenda.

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
