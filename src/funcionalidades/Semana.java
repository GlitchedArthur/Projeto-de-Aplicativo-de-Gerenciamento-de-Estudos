package funcionalidades;

import classesBases.Tarefa;
import dados.GerenciadorCSV;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/*
    A classe Tarefa só tem "inicio" (um número), então o dia e a hora ficam
    juntos nele: inicio = dia * 24 + hora.

    Ex: quarta (dia 2) às 14h -> 2 * 24 + 14 = 62

    Assim o Agenda.organizarAgendaPorInicios() já ordena por dia e hora certinho.
    Os dias vão de 0 (segunda) a 4 (sexta), igual ao JComboBox do AdicionadorFixo.

    A agenda é sempre de uma semana. A segunda-feira dessa semana fica salva no
    semana.csv, pra saber o que já passou (ver agora()).
*/

public class Semana {

    public static final String[] DIAS = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta"};

    // Estudo só é colocado entre essas horas (8h igual ao spinner do AdicionadorFixo).
    public static final int HORA_MIN = 8;
    public static final int HORA_MAX = 22;

    private Semana() {} // Só tem métodos estáticos.

    public static int juntar(int dia, int hora) {
        return dia * 24 + hora;
    }

    public static int dia(int inicio) {
        return inicio / 24;
    }

    public static int hora(int inicio) {
        return inicio % 24;
    }

    // Ex: "Qua 14h-16h"
    public static String texto(Tarefa t) {
        int hora = hora(t.getInicio());
        return DIAS[dia(t.getInicio())].substring(0, 3) + " " + hora + "h-" + (hora + t.getDuracao()) + "h";
    }

    // Diz se a tarefa ocupa alguma hora entre [inicio, inicio + duracao).
    public static boolean bate(Tarefa t, int inicio, int duracao) {
        return t.getDuracao() > 0 && inicio < t.getInicio() + t.getDuracao() && t.getInicio() < inicio + duracao;
    }

    // Diz se o horário está livre na lista. O "ignorar" serve pra quando uma tarefa está sendo movida.
    public static boolean estaLivre(List<? extends Tarefa> tarefas, int inicio, int duracao, Tarefa ignorar) {
        for (Tarefa t : tarefas)
        {
            if (t != ignorar && bate(t, inicio, duracao)) return false;
        }
        return true;
    }

    //*************************** Que semana é essa? ***************************//

    /*
        Agora, no mesmo formato do "inicio", contando a partir da segunda da agenda.
        - Se der negativo, a semana da agenda ainda não começou (foi planejada no fim de semana).
        - Se passar de 5 * 24, a semana da agenda já acabou.
    */
    public static int agora() {
        LocalDateTime agora = LocalDateTime.now();
        long dias = ChronoUnit.DAYS.between(GerenciadorCSV.lerInicioSemana(), agora.toLocalDate());
        return (int) dias * 24 + agora.getHour();
    }

    // Qual dia da agenda é hoje (0 = segunda). Fora da semana da agenda dá -1.
    public static int diaDeHoje() {
        long dias = ChronoUnit.DAYS.between(GerenciadorCSV.lerInicioSemana(), LocalDate.now());
        return (dias >= 0 && dias < DIAS.length) ? (int) dias : -1;
    }

    public static LocalDate segundaDestaSemana() {
        LocalDate hoje = LocalDate.now();
        return hoje.minusDays(hoje.getDayOfWeek().getValue() - 1); // getValue: segunda = 1 ... domingo = 7
    }

    // A semana que vai ser planejada: no sábado e no domingo já é a próxima.
    public static LocalDate segundaParaPlanejar() {
        if (LocalDate.now().getDayOfWeek().getValue() >= 6) return segundaDestaSemana().plusWeeks(1);
        return segundaDestaSemana();
    }
}
