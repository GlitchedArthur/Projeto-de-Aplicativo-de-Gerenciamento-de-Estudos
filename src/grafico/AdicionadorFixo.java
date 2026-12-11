package grafico;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdicionadorFixo extends JFrame implements ActionListener {

    public AdicionadorFixo() {
        super("Adicionar Horário Fixo");

        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        JLabel titulo = new JLabel("Adicione as informações do horário");
        titulo.setFont(new Font("Comic Sans", Font.BOLD, 30));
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

        /*
            A COMPLETAR.
        */

        this.setSize(550,400);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
