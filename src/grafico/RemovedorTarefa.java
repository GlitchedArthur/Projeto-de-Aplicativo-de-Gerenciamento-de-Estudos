package grafico;

import exceptions.SaveFailedException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.NoSuchElementException;
import java.util.Scanner;

/*
    IMCOMPLETO: PRECISA DE UMA FUNÇÃO QUE REMOVA A TAREFA DO SISTEMA E DO CSV.
*/

public class RemovedorTarefa extends JFrame implements ActionListener {

    public RemovedorTarefa() {
        super("Remover Tarefa");

        this.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));

        this.setIconImage(new ImageIcon("src/imgs/PAGE.png").getImage());

        JLabel titulo = new JLabel("Qual o nome da tarefa a remover?");
        titulo.setFont(new Font("Comic Sans", Font.BOLD, 30));
        titulo.setForeground(new Color(0, 205, 0));
        this.add(titulo);

        // Area de inserir o nome da tarefa.
        JPanel areaNome = new JPanel();
        areaNome.setPreferredSize(new Dimension(550, 50));
        JTextField fieldNome = new JTextField(22);
        areaNome.add(fieldNome);
        this.add(areaNome);

        // Botão que remove a tarefa.
        JButton botaoRemoverTarefa = new JButton("Remover");
        botaoRemoverTarefa.setFont(new Font("Comic Sans", Font.BOLD, 14));
        this.add(botaoRemoverTarefa);
        botaoRemoverTarefa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Cria o scanner que lerá as tarefas.
                Scanner leitorTarefas;
                try
                {
                    leitorTarefas = new Scanner(new File("src/dados/horarios.csv"));
                }
                catch (FileNotFoundException ex)
                {
                    System.out.println("aaa");
                    dispose();
                    return;
                }
                leitorTarefas.nextLine();

                // Cria strings e variáveis necessárias.
                String tarefaParaRemover = fieldNome.getText();
                String linhaParaRemover;
                int i = 0;

                while(leitorTarefas.hasNextLine())
                {
                    linhaParaRemover = leitorTarefas.nextLine();
                    if (linhaParaRemover.split(",")[0].equals(tarefaParaRemover))
                    {
                        leitorTarefas.close();
                        removerTarefa(linhaParaRemover);
                        dispose();
                        return;
                    }
                }

                dispose();
            }
        });

        this.setSize(550,180);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    public void removerTarefa(String linhaParaRemover) {
        // Seta na memória os arquivos.
        File novoArq = new File("src/dados/novo.csv");
        File atualArq = new File("src/dados/horarios.csv");

        // Cria o novo.csv
        try { if (!novoArq.createNewFile()) System.out.println("F"); }
        catch (IOException ex) { System.out.println("FFFF"); }

        // Reescreve o horário sem a tarefa tirada.
        try (BufferedWriter escritorNovoArq = new BufferedWriter(new FileWriter(novoArq));
             Scanner leitorArq = new Scanner(atualArq);
             Scanner analisadorArq = new Scanner(atualArq))
        {
            while (leitorArq.hasNextLine() && analisadorArq.hasNextLine())
            {
                if (!analisadorArq.nextLine().equals(linhaParaRemover))
                {
                    escritorNovoArq.write(leitorArq.nextLine());
                    escritorNovoArq.newLine();
                }
                else
                {
                    leitorArq.nextLine();
                }
            }

            // Substitui o arquivo de horários.
            leitorArq.close();
            analisadorArq.close();
            escritorNovoArq.close();
            if (!atualArq.delete()) throw new SaveFailedException();
            if (!novoArq.renameTo(atualArq)) throw new SaveFailedException();

            ExibidorAgenda.atualizar();
        }
        catch (IOException ex)
        {

        }
        catch (SaveFailedException ex)
        {
            System.out.println("FFFFFFFF");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(true);
    }
}
