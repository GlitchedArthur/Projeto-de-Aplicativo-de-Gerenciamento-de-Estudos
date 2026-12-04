package dados;

/*
    Essa variável deve carregar todas as informações de "config.csv".
    AS VARIÁVEIS DEVEM SER ESTÁTICAS. NÃO FAZ SENTIDO OS VALORES
    SEREM DIFERENTES PARA DIFERENTES OBJETOS.

    É interessante que essas variáveis não tenham encapstulamento, pois
    essa classe não precisa ser instanciada, já que todos os seus atributos são
    estáticos.

    ESTÁ IMCOMPLETO
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Config {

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

    // INCOMPLETO.
    // AQUI DEVE PREENCHER OS VALORES DAS VARIÁVEIS.
    public Config() {
        try (Scanner leitorConfig = new Scanner(new File("src/dados/config.csv")))
        {
            leitorConfig.nextLine();

            usuario = leitorConfig.nextLine().split(",")[0];
        }
        catch (FileNotFoundException e)
        {
            System.out.println("erro arq");
        }
        catch (NoSuchElementException e)
        {
            System.out.println("leu ruim");
        }
    }
}
