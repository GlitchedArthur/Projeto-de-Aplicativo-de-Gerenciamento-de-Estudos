package grafico;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemovedorFixo extends JFrame implements ActionListener {

    public RemovedorFixo() {
        super("Remover Horário Fixo");

        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        JLabel titulo = new JLabel("Qual o nome do horário fixo a remover?");
        titulo.setFont(new Font("Comic Sans", Font.BOLD, 25));
        titulo.setForeground(new Color(0, 205, 0));
        this.add(titulo);

        // Area de inserir o nome do horário.
        JPanel areaNome = new JPanel();
        areaNome.setPreferredSize(new Dimension(550, 50));
        JTextField fieldNome = new JTextField(22);
        areaNome.add(fieldNome);
        this.add(areaNome);

        // Botão que remove o horário fixo.
        JButton botaoRemoverFixo = new JButton("Remover");
        botaoRemoverFixo.setFont(new Font("Comic Sans", Font.BOLD, 14));
        this.add(botaoRemoverFixo);
        botaoRemoverFixo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // ADICIONAR ASSIM QUE O SISTEMA DE AGENDA ESTIVER PRONTO

                dispose();
            }
        });

        this.setSize(500,180);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
