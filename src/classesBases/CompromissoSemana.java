package classesBases;

/*
    Compromisso que vale só pra semana atual (consulta, aniversário, prova extra...).
    Funciona igual a um HorarioFixo, mas fica num arquivo separado (compromissos.csv)
    e é apagado quando o usuário encerra a semana.
*/

public class CompromissoSemana extends HorarioFixo {

    public CompromissoSemana(String nome, int inicio, int duracao) {
        super(nome, inicio, duracao);
    }
}
