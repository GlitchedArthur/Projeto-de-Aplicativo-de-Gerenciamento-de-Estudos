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
        Note que as divisões da agenda ficam como parâmetros
     */
    public JPanel agendaSeg;
    public JPanel agendaTer;
    public JPanel agendaQua;
    public JPanel agendaQui;
    public JPanel agendaSex;

    /*
        Dentro do construtor da classe da janela é onde setamos tudo da janela!
     */
    public JanelaPrincipal() {

        super("Projeto de Aplicativo de Gerenciamento de Estudos");
        this.setLayout(new BorderLayout(0, 0));

        Color verde = new Color(0, 205, 0);
        Color verdeEscuro = new Color(0,155, 0);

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
        catch (Exception e)
        {
            System.out.println("Erro no LookAndFeel");
        }

        // Isso seta o icone no topo esquerdo da tela.
        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());


        //***************** Essa parte cria o topo da tela. *************************//
        JPanel topo = new JPanel();
        topo.setPreferredSize(new Dimension(960, 60));

        JLabel tituloTopo = new JLabel();
        tituloTopo.setFont(new Font("Comic Sans", Font.BOLD, 35));
        tituloTopo.setForeground(verde);

        topo.add(tituloTopo);
        this.add(BorderLayout.NORTH, topo);

        // Essa parte decide o que vai aparecer no topo, dependendo do estado atual do usuário.
        int randomizaTitulo;
        switch (Config.estadoAtual)
        {
            case 0:
                randomizaTitulo = (int)(Math.random() * 3);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Todo pronto, " + Config.usuario + "? Vamos começar?"); break;
                    case 1: tituloTopo.setText("Quais as matérias da semana, " + Config.usuario + "?"); break;
                    case 2: tituloTopo.setText("É só colocar aqui que eu organizo tudo, " + Config.usuario + "!"); break;
                }
                break;

            case 1:

                randomizaTitulo = (int)(Math.random() * 2);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Está tendo uma boa pausa, " + Config.usuario + "?"); break;
                    case 1: tituloTopo.setText("Resutaure bem a mente antes da próxima matéria!"); break;
                }
                break;

            case 2:

                randomizaTitulo = (int)(Math.random() * 3);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Todo horário é precioso, " + Config.usuario + "!"); break;
                    case 1: tituloTopo.setText("Planejando a próxima matéria, " + Config.usuario + "?"); break;
                    case 2: tituloTopo.setText("Tudo organizado por aqui, " + Config.usuario + "!"); break;
                }
                break;

            case 3:

                randomizaTitulo = (int)(Math.random() * 3);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Hora de estudar com tudo, " + Config.usuario + "!"); break;
                    case 1: tituloTopo.setText("Concentração máxima, " + Config.usuario + "!"); break;
                    case 2: tituloTopo.setText("A cada dia, sua disciplina cresce, " + Config.usuario + "!"); break;
                }
                break;

            case 4:

                randomizaTitulo = (int)(Math.random() * 3);
                switch (randomizaTitulo)
                {
                    case 0: tituloTopo.setText("Está aí, " + Config.usuario + "? Houve um imprevisto?"); break;
                    case 1: tituloTopo.setText(Config.usuario + "! Seu próximo horário está passando!"); break;
                    case 2: tituloTopo.setText("Algum imprevisto, " + Config.usuario + "? Me atualize!"); break;
                }
                break;
        }
        //***************************************************************************//



        //**************** Essa parte cria o lado esquerdo da tela. *****************//

        JPanel ladoEsquerdo = new JPanel();
        ladoEsquerdo.setPreferredSize(new Dimension(260, 600));
        ladoEsquerdo.setBorder(BorderFactory.createLineBorder(verde, 1));
        this.add(BorderLayout.WEST, ladoEsquerdo);

        // Icone do PAGE.
        JLabel imagemPAGE = new JLabel(new ImageIcon("src/imgs/PAGE TEXTO.png"));
        imagemPAGE.setMaximumSize(new Dimension(80, 80));
        ladoEsquerdo.add(imagemPAGE);

        // Todos os botões ficam aqui.
        JButton botaoAddTarefa = new JButton("  Adicionar Tarefa  ");
        botaoAddTarefa.setForeground(verde);
        botaoAddTarefa.addActionListener(new AdicionadorTarefa());
        ladoEsquerdo.add(botaoAddTarefa);

        JButton botaoRemTarefa = new JButton("   Remover Tarefa   ");
        botaoRemTarefa.setForeground(verde);
        botaoRemTarefa.addActionListener(new RemovedorTarefa());
        ladoEsquerdo.add(botaoRemTarefa);

        JButton botaoAddFixo = new JButton("Adicionar Horário Fixo");
        botaoAddFixo.setForeground(verde);
        botaoAddFixo.addActionListener(new AdicionadorFixo());
        ladoEsquerdo.add(botaoAddFixo);

        JButton botaoRemFixo = new JButton("Remover Horário Fixo");
        botaoRemFixo.setForeground(verde);
        botaoRemFixo.addActionListener(new RemovedorFixo());
        ladoEsquerdo.add(botaoRemFixo);

        JButton botaoPreenchedor = new JButton("Preenchedor Automático");
        botaoPreenchedor.addActionListener(new JanelaPreenchedor());
        botaoPreenchedor.setForeground(verde);
        ladoEsquerdo.add(botaoPreenchedor);

        JButton botaoModificador = new JButton("  Modificar Agenda  ");
        botaoModificador.setForeground(verde);
        botaoModificador.addActionListener(new JanelaModificador());
        ladoEsquerdo.add(botaoModificador);

        JButton botaoPreferencias = new JButton("Configurar Preferências");
        botaoPreferencias.setForeground(verde);
        botaoPreferencias.addActionListener(new JanelaPreferencias());
        ladoEsquerdo.add(botaoPreferencias);
        //***************************************************************************//



        //*********** Essa parte cria o centro, com a agenda do usuário. ************//

        // Area da agenda.
        JPanel areaAgenda = new JPanel();
        areaAgenda.setLayout(new GridLayout());
        this.add(areaAgenda);

        // Todas as divisões dos dias da semana de Segunda a Sexta.
        agendaSeg = new JPanel();
        agendaSeg.setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        agendaSeg.setBorder(BorderFactory.createLineBorder(verde, 1));
        agendaSeg.setBackground(Color.WHITE);
        areaAgenda.add(agendaSeg);

        agendaTer = new JPanel();
        agendaTer.setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        agendaTer.setBorder(BorderFactory.createLineBorder(verde, 1));
        agendaTer.setBackground(Color.WHITE);
        areaAgenda.add(agendaTer);

        agendaQua = new JPanel();
        agendaQua.setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        agendaQua.setBorder(BorderFactory.createLineBorder(verde, 1));
        agendaQua.setBackground(Color.WHITE);
        areaAgenda.add(agendaQua);

        agendaQui = new JPanel();
        agendaQui.setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        agendaQui.setBorder(BorderFactory.createLineBorder(verde, 1));
        agendaQui.setBackground(Color.WHITE);
        areaAgenda.add(agendaQui);

        agendaSex = new JPanel();
        agendaSex.setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        agendaSex.setBorder(BorderFactory.createLineBorder(verde, 1));
        agendaSex.setBackground(Color.WHITE);
        areaAgenda.add(agendaSex);

        // Cria os topos que dizem o dia da semana encima de cada divisão.
        JPanel segunda = new JPanel();
        JLabel segundaTexto = new JLabel("SEGUNDA");
        segundaTexto.setFont(new Font("Comic Sans", Font.BOLD, 18));
        segunda.setPreferredSize(new Dimension(138, 30));
        segunda.setBackground(verdeEscuro);
        segunda.add(segundaTexto);
        agendaSeg.add(segunda);

        JPanel terca = new JPanel();
        JLabel tercaTexto = new JLabel("TERÇA");
        tercaTexto.setFont(new Font("Comic Sans", Font.BOLD, 18));
        terca.setPreferredSize(new Dimension(138, 30));
        terca.setBackground(verdeEscuro);
        terca.add(tercaTexto);
        agendaTer.add(terca);

        JPanel quarta = new JPanel();
        JLabel quartaTexto = new JLabel("QUARTA");
        quartaTexto.setFont(new Font("Comic Sans", Font.BOLD, 18));
        quarta.setPreferredSize(new Dimension(138, 30));
        quarta.setBackground(verdeEscuro);
        quarta.add(quartaTexto);
        agendaQua.add(quarta);

        JPanel quinta = new JPanel();
        JLabel quintaTexto = new JLabel("QUINTA");
        quintaTexto.setFont(new Font("Comic Sans", Font.BOLD, 18));
        quinta.setPreferredSize(new Dimension(138, 30));
        quinta.setBackground(verdeEscuro);
        quinta.add(quintaTexto);
        agendaQui.add(quinta);

        JPanel sexta = new JPanel();
        JLabel sextaTexto = new JLabel("SEXTA");
        sextaTexto.setFont(new Font("Comic Sans", Font.BOLD, 18));
        sexta.setPreferredSize(new Dimension(138, 30));
        sexta.setBackground(verdeEscuro);
        sexta.add(sextaTexto);
        agendaSex.add(sexta);

        //***************************************************************************//

        this.setVisible(true);
        this.setSize(960,600);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Faz com que fechar essa janela encerre o programa.
    }
}
