package grafico;

import dados.Config;

import javax.swing.*;
import java.awt.*;

/*
    Esse pacote vai ser tudo envolvendo a interface gráfica. Eu imagino que
    vocês não tenham visto JavaSwing então melhor eu ficar com a maioria disso
    (apesar de não ser tão dificil! Esse vídeo aqui explica quase
    tudo em +/- 1 hora: https://youtu.be/w7EQDB7m9tc?si=rbmSdbriZf9iRs4-

    DETALHE: Separando os arquivos Java em arquivos diferentes, temos PACOTES
    (packages). Para que se comunicem com o App, é só importar como um pacote.
*/

public class JanelaPrincipal extends JFrame {

    /*
        Dentro do construtor da classe da janela é onde setamos tudo da janela!
     */
    public JanelaPrincipal() {

        super("Projeto de Aplicativo de Gerenciamento de Estudos");
        this.setLayout(new BorderLayout());

        /*
            Esse try altera o LookAndFeel, ou seja, o visual da janela, para o estilo "Nimbus".
            É importante NÃO alterar esse estilo no meio do projeto, pois ele altera o tamanho
            de botões e textos!
        */
        try
        {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        }
        catch (Exception e) {}


        //***************** Essa parte cria o topo da tela. *************************//
        JPanel topo = new JPanel();

        JLabel tituloTopo = new JLabel();
        tituloTopo.setFont(new Font("Comic Sans", Font.BOLD, 35));

        topo.add(tituloTopo);
        this.add(BorderLayout.NORTH, topo);

        // IMCOMPLETO.
        switch (Config.estadoAtual)
        {
            case 0:
                int randomizaTitulo = (int)(Math.random() * 3);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Vamos começar, " + Config.usuario + "?"); break;
                    case 1: tituloTopo.setText("Quais as matérias da semana, " + Config.usuario + "?"); break;
                    case 2: tituloTopo.setText("É só colocar aqui que eu organizo tudo, " + Config.usuario + "!"); break;
                }
                break;

            case 1: break;

            case 2: break;

            case 3: break;

            case 4: break;
        }
        //***************************************************************************//

        this.setVisible(true);
        this.setSize(960,600);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Faz com que fechar essa janela encerre o programa.
    }
}
