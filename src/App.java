import dados.Config;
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

public class App {

    public static void main(String[] args) throws Exception {

        // Leia os comentários do construtor da classe para entender a importância dele aqui.
        Config config = new Config();

        System.out.println("Hello, World!");

        JanelaPrincipal janelaPrincipal = new JanelaPrincipal();
    }
}
