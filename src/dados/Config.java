package dados;

/*
    Essa variável deve carregar todas as informações de "config.csv".
    AS VARIÁVEIS DEVEM SER ESTÁTICAS. NÃO FAZ SENTIDO OS VALORES
    SEREM DIFERENTES PARA DIFERENTES OBJETOS.

    É interessante que essas variáveis não tenham encapsulamento, pois
    essa classe não precisa ser instanciada, já que todos os seus atributos são
    estáticos.

    ESTÁ IMCOMPLETO
*/

import exceptions.ConfigSaveFailedException;
import grafico.JanelaPrincipal;

import javax.swing.*;
import java.io.*;
import java.util.Date;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class Config {

    // Esse é o arquivo config.csv.
    static File configCSV = new File("src/dados/config.csv");

    /*
       Esse é o nome do usuário. Se não houver, será considerado
       que o usuário abriu o app pela primeira vez e será pedido o
       nome.
    */
    static public String usuario;

    /*
        Esse estado atual pode ser:
        0 = Usuário não inseriu nenhuma tarefa na semana ainda.
        1 = Usuário está em um horário sem nada no cronograma.
        2 = Usuário está em um horário reservado para uma não tarefa.
        3 = Usuário está em um horário de tarefa.
        4 = Usuário está demorando para registrar que está fazendo a tarefa.
    */
    static public int estadoAtual;

    static public int maximoHorasSeguidas, pausaPorMaterias;

    /*
        Essa rigidez pode ser:
        0 = Tranquilo, ou seja, o tempo as tarefas será mais baixo.
        1 = Normal, auto explicativo.
        2 = Rigido, ou seja, o tempo das tarefas será maior.

        Isso afetará a pontuação.
    */
    static public int rigidez;

    static public int pontuacao, metaPontos;

    // Esse servirá por enquanto apenas para ativar ou não a opção de modificar a agenda.
    // Deve ser ativado quando a agenda for preenchida.
    static public boolean agendaPreenchida;

    private Config() {} // Config não pode ser instanciado.

    /*
        Dentro de carregarConfig, todas as variáveis devem ser carregadas
        do CSV. Se não houver nenhum nome de usuário no CSV, ele irá chamar o métod0
        que irá pedir o nome do usuário.
     */
    public static boolean carregarConfig() {

        try (Scanner leitorConfig = new Scanner(configCSV))
        {
            leitorConfig.nextLine();

            String[] dadosConfig = leitorConfig.nextLine().split(",");

            usuario = dadosConfig[0];

            estadoAtual = Integer.parseInt(dadosConfig[1]);

            maximoHorasSeguidas = Integer.parseInt(dadosConfig[2]);

            pausaPorMaterias = Integer.parseInt(dadosConfig[3]);

            rigidez = Integer.parseInt(dadosConfig[4]);

            pontuacao = Integer.parseInt(dadosConfig[5]);

            metaPontos = Integer.parseInt(dadosConfig[6]);

            agendaPreenchida = Boolean.parseBoolean(dadosConfig[7]);

            leitorConfig.close();

            if (usuario.isEmpty()) pedirNomeUsuarioNovo(); // Verifica se é um usuário novo.
        }
        catch (FileNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, "O arquivo de configurações não foi encontrado.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro Fatal", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        catch (RuntimeException e)
        {
            JOptionPane.showMessageDialog(null, "Houve um erro na leitura das configurações.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro Fatal", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /*
        !!!  !ATENÇÃO!  !!!

        Toda vez que um valor de Config for alterado, esse métod0 deve ser chamado!!!

        Ele atualiza os valores de Config no config.csv.

        Como pode ver, ele pega todos os dados em duas linhas, deleta o arquivo original
        e cria um novo de mesmo nome e com os dados atualizados. Praticamente tod0 sistema
        de salvar dados funciona assim.
     */
    public static void salvarConfigCSV() {
        try (Scanner leitorConfig = new Scanner(configCSV))
        {
            String linha1 = leitorConfig.nextLine();
            String linha2 = String.join(",", usuario, Integer.toString(estadoAtual), Integer.toString(maximoHorasSeguidas),
                                        Integer.toString(pausaPorMaterias), Integer.toString(rigidez), Integer.toString(pontuacao),
                                        Integer.toString(metaPontos), Boolean.toString(agendaPreenchida));

            leitorConfig.close(); // OBRIGATÓRIO. Caso contrário, config.csv não pode ser deletado.

            // Se algum desses if ativar, provavelmente o config.csv foi deletado.
            if (!configCSV.delete()) throw new ConfigSaveFailedException();
            if (!configCSV.createNewFile()) throw new ConfigSaveFailedException();

            BufferedWriter recriadorConfig = new BufferedWriter(new FileWriter(configCSV));

            recriadorConfig.write(linha1);
            recriadorConfig.newLine();
            recriadorConfig.write(linha2);

            recriadorConfig.close(); // TAMBÉM OBRIGATÓRIO.
        }
        catch (FileNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, "O arquivo de configurações não foi encontrado e os dados não foram salvos.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(null, "Houve um erro ao de escritura das configurações e os dados não foram salvos.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
        catch (ConfigSaveFailedException e)
        {
            JOptionPane.showMessageDialog(null, "Houve um erro ao salvar os dados não foram salvos.\nPor favor, reinstale o app.\nSe acredita que isso é um bug, reporte aos desenvolvedores.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    /*
        Esse métod0 é chamado caso o nome lido na inicialização seja vazio.
     */
    public static void pedirNomeUsuarioNovo() {

        usuario = JOptionPane.showInputDialog(null, "SEJA BEM VINDO AO PAGE!\n\nPara começarmos, digite o seu nome.", "Bem vindo!", JOptionPane.QUESTION_MESSAGE);

        if (usuario.indexOf(',') != -1) // Se o nome tiver virgulas, vai quebrar o sistema de leitura na inicialização.
        {
            JOptionPane.showMessageDialog(null, "O nome não pode conter vírgulas.");
            pedirNomeUsuarioNovo();
            return;
        }
        else if (usuario.length() > 10)
        {
            JOptionPane.showMessageDialog(null, "O nome deve ter no máximo 10 caracteres.");
            pedirNomeUsuarioNovo();
            return;
        }
        else if (usuario.isEmpty()) // Como o nome estar vazio é o que ativa pedir o nome, ele não pode ser vazio depois disso.
        {
            JOptionPane.showMessageDialog(null, "O nome não pode estar vazio.");
            pedirNomeUsuarioNovo();
            return;
        }

        salvarConfigCSV();
    }

    public void verificarEstado() {
        Date dataAoAbrir = new Date();

        /*
            Aqui deve verificar se o horário está dentro do horário de uma tarefa.
        */
        /*
            Se ativar, deve verificar se já passou muito tempo desde o início da tarefa
            e ela ainda não foi registrada como iniciada.
        */


        /*
            Se não estiver nesse horário, verifica se está em um horário de não tarefa.
        */


        /*
            Aqui deve verificar se o horário atual ultrapassou o horário de uma tarefa não registrada
            como inciada. Considerando que as tarefas só surgem na agenda após o preenchimento automático.
        */
    }
}
