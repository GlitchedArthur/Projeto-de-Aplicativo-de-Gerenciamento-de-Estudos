package grafico;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPreenchedor extends JFrame implements ActionListener {

    public JanelaPreenchedor() {
        this.setLayout(new FlowLayout());

        

        this.setSize(500,300);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
