package funcionalidades.preenchedor;

import funcionalidades.Agenda;
import funcionalidades.EditorAgenda;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Preenchedor implements EditorAgenda {

    public void setarHorarios() {
        try (Scanner leitorTarefa = new Scanner(new File("src/dados/horarios.csv")))
        {
            leitorTarefa.nextLine();

             while (leitorTarefa.hasNextLine())
             {
                 String linhaTarefa = leitorTarefa.nextLine();

                 int dificuldade = Integer.parseInt(linhaTarefa.split(",")[1]);
                 int prioridade = Integer.parseInt(linhaTarefa.split(",")[2]);

                 definirHorarioComDuracao(linhaTarefa.split(",")[0], dificuldade, prioridade);
             }
        }
        catch (FileNotFoundException e)
        {

        }
    }

    public void definirHorarioComDuracao(String nome, int dificuldade, int prioridade) {

    }

    @Override
    public void colocarHorariosTarefasCSV() {

    }
}
