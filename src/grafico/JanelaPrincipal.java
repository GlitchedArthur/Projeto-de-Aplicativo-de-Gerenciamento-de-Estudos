package grafico;

import javax.swing.*;

/*
    Esse pacote vai ser tudo envolvendo a interface gráfica. Eu imagino que
    vocês não tenham visto JavaSwing então melhor eu ficar com a maioria disso
    (apesar de não ser tão dificil! Esse vídeo aqui explica quase
    tudo em +/- 1 hora: https://youtu.be/w7EQDB7m9tc?si=rbmSdbriZf9iRs4-

    DETALHE: Separando os arquivos Java em arquivos diferentes, temos PACOTES
    (packages). Para que se comunicem com o App, é só importar como um pacote
*/

public class JanelaPrincipal extends JFrame {

    public JanelaPrincipal() {
        super("Titulo Placeholder");

        this.setVisible(true);
    }
}
