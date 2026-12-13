package funcionalidades;

import classesBases.Tarefa;

import java.util.ArrayList;
import java.util.Comparator;

public class Agenda {

    /*
        Esse ArrayList deve guardar as tarefas na memória. Veja que, para que a tarefa
        faça parte da agenda, ela deve ter início e duração, e isso deve ser adicionado apenas com
        o preenchimento automático.
    */
    public static ArrayList<Tarefa> agenda = new ArrayList<>();

    private Agenda() {} // Agenda não deve ser instanciada.

    /*
        Lembrando que a hora de início deve ser definida pelo preenchimento automático.
    */
    public static void organizarAgendaPorInicios() {
        agenda.sort(Comparator.comparing(Tarefa::getInicio));
    }
}
