package grafico;

import dados.Config;
import exceptions.InvalidConfigValueException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPreferencias extends JFrame implements ActionListener {

    public JanelaPreferencias() {
        super("Configurar Preferências");
        this.setLayout(new FlowLayout());

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        // Area de inserir as horas máximas de estudo
        JPanel areaHorasSeguidas = new JPanel();
        areaHorasSeguidas.setPreferredSize(new Dimension(450, 50));
        JLabel textoHorasSeguidas = new JLabel("Limite de horas seguidas de estudo: ");
        textoHorasSeguidas.setFont(new Font("Comic Sans", Font.BOLD, 14));
        JLabel textoHorasSeguidas2 = new JLabel("(Por padrão, esse limite é 5)");
        JTextField fieldHorasSeguidas = new JTextField(String.valueOf(Config.maximoHorasSeguidas), 3);
        areaHorasSeguidas.add(textoHorasSeguidas);
        areaHorasSeguidas.add(textoHorasSeguidas2);
        areaHorasSeguidas.add(fieldHorasSeguidas);
        this.add(areaHorasSeguidas);

        // Area de inserir o número de horas de pausa por matéria
        JPanel areaHorasPausa = new JPanel();
        areaHorasPausa.setPreferredSize(new Dimension(450, 50));
        JLabel textoHorasPausa = new JLabel("      Horas de pausa por matéria: ");
        textoHorasPausa.setFont(new Font("Comic Sans", Font.BOLD, 14));
        JLabel textoHorasPausa2 = new JLabel("(Por padrão, esse tempo é 1)      ");
        JTextField fieldHorasPausa = new JTextField(String.valueOf(Config.pausaPorMaterias), 3);
        areaHorasPausa.add(textoHorasPausa);
        areaHorasPausa.add(textoHorasPausa2);
        areaHorasPausa.add(fieldHorasPausa);
        this.add(areaHorasPausa);

        // Area de inserir a rigídez.
        JPanel areaRigidez = new JPanel();
        areaRigidez.setPreferredSize(new Dimension(450, 80));
        JLabel textoRigidez = new JLabel("Nível de rigidez: ");
        textoRigidez.setFont(new Font("Comic Sans", Font.BOLD, 14));
        JLabel textoRigidez2 = new JLabel("(Isso afeta o quão grande serão o tempo das tarefas)");
        JRadioButton rigidezTranquilo = new JRadioButton("Tranquilo");
        JRadioButton rigidezNormal = new JRadioButton("Normal");
        JRadioButton rigidezRigido = new JRadioButton("Rígido");

        try
        {
            if (Config.rigidez == 0) rigidezTranquilo.setSelected(true);
            else if (Config.rigidez == 1) rigidezNormal.setSelected(true);
            else if (Config.rigidez == 2) rigidezRigido.setSelected(true);
            else throw new InvalidConfigValueException("rigidez");
        }
        catch (InvalidConfigValueException e)
        {
            System.out.println("Valor invalido de rigidez");
        }

        ButtonGroup rigidez = new ButtonGroup();
        rigidez.add(rigidezTranquilo);
        rigidez.add(rigidezNormal);
        rigidez.add(rigidezRigido);

        areaRigidez.add(textoRigidez);
        areaRigidez.add(textoRigidez2);
        areaRigidez.add(rigidezTranquilo);
        areaRigidez.add(rigidezNormal);
        areaRigidez.add(rigidezRigido);
        this.add(areaRigidez);

        // O botão de enviar as preferências.
        JPanel areaBotao = new JPanel();
        JButton botaoSalvarPreferencias = new JButton("Salvar");
        botaoSalvarPreferencias.setFont(new Font("Comic Sans", Font.BOLD, 14));
        areaBotao.add(botaoSalvarPreferencias);
        this.add(areaBotao);
        botaoSalvarPreferencias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try
                {
                    if (Integer.parseInt(fieldHorasSeguidas.getText()) <= 0) throw new NumberFormatException();

                    Config.maximoHorasSeguidas = Integer.parseInt(fieldHorasSeguidas.getText());
                }
                catch (NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(null, "Insira um valor valído para as horas máximas de estudo seguido.", "Valor Inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try
                {
                    if (Integer.parseInt(fieldHorasPausa.getText()) <= 0) throw new NumberFormatException();

                    Config.pausaPorMaterias = Integer.parseInt(fieldHorasPausa.getText());
                }
                catch (NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(null, "Insira um valor valído para as horas de pausa.", "Valor Inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (rigidezTranquilo.isSelected()) Config.rigidez = 0;
                else if (rigidezNormal.isSelected()) Config.rigidez = 1;
                else Config.rigidez = 2;

                Config.salvarConfigCSV();

                dispose();
            }
        });

        this.setSize(450,280);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
