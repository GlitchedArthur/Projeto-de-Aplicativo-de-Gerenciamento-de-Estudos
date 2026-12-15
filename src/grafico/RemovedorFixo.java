package grafico;

import exceptions.SaveFailedException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Scanner;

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
                Scanner leitorFixo;
                try
                {
                    leitorFixo = new Scanner(new File("src/dados/horariosfixos.csv"));
                }
                catch (FileNotFoundException ex)
                {
                    System.out.println("aaa");
                    dispose();
                    return;
                }
                leitorFixo.nextLine();

                // Cria strings e variáveis necessárias.
                String fixoParaRemover = fieldNome.getText();
                String linhaParaRemover;
                int i = 0;

                while(leitorFixo.hasNextLine())
                {
                    linhaParaRemover = leitorFixo.nextLine();
                    if (linhaParaRemover.split(",")[0].equals(fixoParaRemover))
                    {
                        leitorFixo.close();
                        removerFixo(linhaParaRemover);
                        dispose();
                        return;
                    }
                }

                dispose();
            }
        });

        this.setSize(500,180);
        this.setResizable(false); // Isso impede que a tela seja máximizada, evitando que bagunce as coisas na tela.
        this.setLocationRelativeTo(null); // Faz com que a janela apareça no centro da tela.
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Faz com que fechar essa janela feche apenas essa janela.
    }

    public void removerFixo(String linhaParaRemover) {
        // Seta na memória os arquivos.
        File novoArq = new File("src/dados/novo.csv");
        File atualArq = new File("src/dados/horariosfixos.csv");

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
