package dados;

import classesBases.CompromissoSemana;
import classesBases.HorarioFixo;
import classesBases.TarefaEstudo;
import funcionalidades.Agenda;
import funcionalidades.Semana;

import javax.swing.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/*
    Lê e grava os dados nos CSVs.

    Os que já existiam (o formato é o que o grupo criou):
    horarios.csv:      nome,dificuldade,prioridade,concluido,duracao,inicio,pontos
    horariosfixos.csv: nome,concluido,duracao,inicio,pontos

    Os novos (criados sozinhos na primeira vez que salvar):
    urgencias.csv:     nome,urgencia              (urgência de cada tarefa)
    compromissos.csv:  nome,concluido,duracao,inicio,pontos   (horários só dessa semana)
    semana.csv:        inicioSemana               (a segunda-feira da semana da agenda)

    No horarios.csv ficam duas coisas:
    - o cadastro da tarefa (duracao 0), que o AdicionadorTarefa já escreve;
    - os blocos que o preenchedor colocou na agenda (duracao maior que 0).

    O "inicio" segue a regra da classe Semana (dia * 24 + hora).
*/

public class GerenciadorCSV {

    static File horariosCSV = new File("src/dados/horarios.csv");
    static File fixosCSV = new File("src/dados/horariosfixos.csv");
    static File semanaCSV = new File("src/dados/semana.csv");

    static final String CABECALHO_HORARIOS = "nome,dificuldade,prioridade,concluido,duracao,inicio,pontos";
    static final String CABECALHO_FIXOS = "nome,concluido,duracao,inicio,pontos";

    private GerenciadorCSV() {} // Só tem métodos estáticos.

    //******************************* Tarefas *******************************//

    public static ArrayList<TarefaEstudo> lerTarefas() {
        ArrayList<TarefaEstudo> tarefas = new ArrayList<>();

        for (String[] dados : lerLinhas(horariosCSV))
        {
            try
            {
                TarefaEstudo t = new TarefaEstudo(dados[0], Integer.parseInt(dados[1]), Integer.parseInt(dados[2]));

                // O AdicionadorTarefa só escreve as 5 primeiras colunas, então o resto pode não existir.
                if (dados.length > 3) t.setConcluido(dados[3].equals("1"));
                if (dados.length > 4) t.setDuracao(Integer.parseInt(dados[4]));
                if (dados.length > 5) t.setInicio(Integer.parseInt(dados[5]));
                if (dados.length > 6) t.setPontos(Integer.parseInt(dados[6]));

                tarefas.add(t);
            }
            catch (NumberFormatException | ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Linha inválida no horarios.csv, foi ignorada.");
            }
        }
        return tarefas;
    }

    public static void salvarTarefas(ArrayList<TarefaEstudo> tarefas) {
        ArrayList<String> linhas = new ArrayList<>();

        for (TarefaEstudo t : tarefas)
        {
            linhas.add(String.join(",", t.getNome(), Integer.toString(t.getDificuldade()), Integer.toString(t.getPrioridade()),
                                   t.isConcluido() ? "1" : "0", Integer.toString(t.getDuracao()),
                                   Integer.toString(t.getInicio()), Integer.toString(t.getPontos())));
        }
        escrever(horariosCSV, CABECALHO_HORARIOS, linhas);
    }

    // Cadastra uma tarefa nova, sem horário (igual o AdicionadorTarefa faz).
    public static void adicionarTarefa(String nome, int dificuldade, int prioridade) {
        ArrayList<TarefaEstudo> tarefas = lerTarefas();
        tarefas.add(new TarefaEstudo(nome.trim(), dificuldade, prioridade));
        salvarTarefas(tarefas);
    }

    // Tira o cadastro, todos os blocos e a urgência com esse nome. Retorna false se não achou nenhum.
    public static boolean removerTarefa(String nome) {
        ArrayList<TarefaEstudo> tarefas = lerTarefas();
        boolean achou = tarefas.removeIf(t -> t.getNome().equalsIgnoreCase(nome.trim()));
        salvarTarefas(tarefas);

        return achou;
    }

    public static boolean existeTarefa(String nome) {
        for (TarefaEstudo t : lerTarefas())
        {
            if (t.getNome().equalsIgnoreCase(nome.trim())) return true;
        }
        return false;
    }

    // Acha na lista o bloco com esse nome e esse início (é assim que um bloco é identificado).
    public static TarefaEstudo acharBloco(ArrayList<TarefaEstudo> tarefas, String nome, int inicio) {
        for (TarefaEstudo t : tarefas)
        {
            if (t.temHorario() && t.getNome().equals(nome) && t.getInicio() == inicio) return t;
        }
        return null;
    }

    //********************** Horários Fixos e Compromissos **********************//

    // Todos os horários reservados: os fixos (rotina) e os compromissos dessa semana.
    public static ArrayList<HorarioFixo> lerFixos() {
        return lerHorarios(fixosCSV);
    }

    private static ArrayList<HorarioFixo> lerHorarios(File arquivo) {
        ArrayList<HorarioFixo> horarios = new ArrayList<>();

        for (String[] dados : lerLinhas(arquivo))
        {
            try
            {
                int inicio = Integer.parseInt(dados[3]);
                int duracao = Integer.parseInt(dados[2]);
                horarios.add(new HorarioFixo(dados[0], inicio, duracao));
            }
            catch (NumberFormatException | ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Linha inválida no " + arquivo.getName() + ", foi ignorada.");
            }
        }
        return horarios;
    }

    private static void salvarHorarios(File arquivo, ArrayList<HorarioFixo> horarios) {
        ArrayList<String> linhas = new ArrayList<>();

        for (HorarioFixo h : horarios)
        {
            linhas.add(String.join(",", h.getNome(), "0", Integer.toString(h.getDuracao()), Integer.toString(h.getInicio()), "0"));
        }
        escrever(arquivo, CABECALHO_FIXOS, linhas);
    }

    // Horário da rotina, que continua de uma semana pra outra.
    public static String adicionarFixo(String nome, int dia, int hora, int duracao) {
        return adicionarHorario(fixosCSV, nome, dia, hora, duracao);
    }

    /*
        Retorna a mensagem de erro, ou null se deu certo.
        Se o horário cair em cima de algum bloco de estudo, o bloco sai (o horário reservado tem preferência).
    */
    private static String adicionarHorario(File arquivo, String nome, int dia, int hora, int duracao) {
        if (nome.trim().isEmpty() || nome.contains(",")) return "Insira um nome (sem vírgula).";
        if (duracao <= 0 || hora + duracao > 24) return "Duração inválida. O horário não pode passar da meia-noite.";

        int inicio = Semana.juntar(dia, hora);
        if (!Semana.estaLivre(lerFixos(), inicio, duracao, null)) return "Esse horário bate com outro horário reservado.";

        ArrayList<HorarioFixo> horarios = lerHorarios(arquivo);
        horarios.add(new HorarioFixo(nome.trim(), inicio, duracao));
        salvarHorarios(arquivo, horarios);

        ArrayList<TarefaEstudo> tarefas = lerTarefas();
        tarefas.removeIf(t -> Semana.bate(t, inicio, duracao));
        salvarTarefas(tarefas);

        return null;
    }

    // Tira todos os horários (fixos e compromissos) com esse nome. Retorna false se não achou nenhum.
    public static boolean removerFixo(String nome) {
        ArrayList<HorarioFixo> fixos = lerHorarios(fixosCSV);

        boolean achou = fixos.removeIf(f -> f.getNome().equalsIgnoreCase(nome.trim()));

        salvarHorarios(fixosCSV, fixos);
        return achou;
    }

    //******************************* Semana *******************************//

    // A segunda-feira da semana da agenda. Se ainda não tiver nada salvo, é a desta semana.
    public static LocalDate lerInicioSemana() {
        for (String[] dados : lerLinhas(semanaCSV))
        {
            try
            {
                return LocalDate.parse(dados[0]);
            }
            catch (RuntimeException e)
            {
                break;
            }
        }
        return Semana.segundaDestaSemana();
    }

    public static void salvarInicioSemana(LocalDate segunda) {
        ArrayList<String> linhas = new ArrayList<>();
        linhas.add(segunda.toString());
        escrever(semanaCSV, "inicioSemana", linhas);
    }

    /*
        Fim de semana: tira todos os blocos de estudo e os compromissos dessa semana.
        Os cadastros das tarefas e a rotina fixa continuam.
    */
    public static void encerrarSemana() {
        ArrayList<TarefaEstudo> tarefas = lerTarefas();
        tarefas.removeIf(TarefaEstudo::temHorario);
        salvarTarefas(tarefas);
    }

    //******************************* Agenda *******************************//

    /*
        Coloca no Agenda.agenda tudo que tem horário (fixos, compromissos e blocos de estudo)
        e ordena pelo início. Os cadastros sem horário não entram, como diz o
        comentário da classe Agenda.
    */
    public static void carregarAgenda() {
        Agenda.agenda.clear();
        Agenda.agenda.addAll(lerFixos());

        for (TarefaEstudo t : lerTarefas())
        {
            if (t.temHorario()) Agenda.agenda.add(t);
        }

        Agenda.organizarAgendaPorInicios();
    }

    //*************************** Leitura e escrita ***************************//

    // Lê o arquivo e devolve cada linha (menos o cabeçalho) já separada por vírgula.
    // Se o arquivo não existir ainda, volta vazio (ele é criado no primeiro salvar).
    private static ArrayList<String[]> lerLinhas(File arquivo) {
        ArrayList<String[]> linhas = new ArrayList<>();
        if (!arquivo.exists()) return linhas;

        try (Scanner leitor = new Scanner(arquivo))
        {
            if (leitor.hasNextLine()) leitor.nextLine(); // pula o cabeçalho

            while (leitor.hasNextLine())
            {
                String linha = leitor.nextLine();
                if (!linha.isBlank()) linhas.add(linha.split(","));
            }
        }
        catch (FileNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, "O arquivo " + arquivo.getName() + " não foi encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
        }

        return linhas;
    }

    // Reescreve o arquivo inteiro. Sempre termina com quebra de linha, porque o
    // AdicionadorTarefa escreve a próxima tarefa no fim do arquivo.
    private static void escrever(File arquivo, String cabecalho, ArrayList<String> linhas) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(arquivo)))
        {
            escritor.write(cabecalho);
            escritor.newLine();

            for (String linha : linhas)
            {
                escritor.write(linha);
                escritor.newLine();
            }
        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(null, "Houve um erro ao salvar " + arquivo.getName() + ".", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
