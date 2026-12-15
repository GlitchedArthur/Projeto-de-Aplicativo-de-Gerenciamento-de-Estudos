import dados.Config;
import funcionalidades.VerificadorEstado;
import grafico.AvisoAtrasadas;
import grafico.JanelaPrincipal; // Isso importa a classe "JanelaPrincipal, em "grafico"

/*
    TALVEZ SEJA MELHOR COLOCAR O "App" EM UM ARQUIVO/PACOTE TAMBÉM
 */

/*
    OBSERVAÇÃO: As coisas que forem ser ativadas pela interface gráfica (por exemplo,
    um botão que faz algo) deve ser chamado na classe da inteface gráfica, mas imagino
    que não será necessário programar tudo nela! Pode-se criar as classes que fazem o
    trabalho duro em outra pasta e importá-las na classe da interface, para separar
    melhor as funções.
 */

/*
    OBSERVAÇÃO PARA O PROFESSOR: Os comentários que você verá foram para nós mesmos
    que fizemos o projeto entendermos o funcionamento, devido a inevitável conexão
    que as funcionalidades teriam, então tinhamos que entender um pouco cada coisa
    do outro! Se houver algo que não entender dos comentários, talvez seja algo
    que foi deletado ou era para ser implementado mas mudou-se de ideia.
*/

public class App {

    public static void main(String[] args) {

        // Carrega as informações das configurações. Se falhar, para o programa.
        if (!Config.carregarConfig()) return;

        JanelaPrincipal janelaPrincipal = new JanelaPrincipal();
        grafico.ExibidorAgenda.iniciar(janelaPrincipal);

        VerificadorEstado.verificar(); // Verifica o estado. Veja Config.java para entender o que é.
        AvisoAtrasadas.verificar();
    }
}
