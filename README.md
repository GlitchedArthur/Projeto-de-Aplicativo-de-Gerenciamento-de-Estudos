PAGE - Projeto de Aplicativo de Gerenciamento de Estudos

O nosso Projeto de POO será um aplicativo que auxilia o gerenciamento da rotina do usuário, especialmente voltado
aos estudos, onde esse organiza de maneira automática suas atividades e tempo de estudo com base em fatores como sua 
dificuldade; monitora sua frequência de comprimento da rotina a partir de um sistema de pontuação; recomenda alterações
em caso de necessidade de alterar, seja antes ou depois do horário; e realiza tudo baseado em uma agenda semanal.


Para ser mais específico:

O usuário deve inserir os horários que estão reservados, seja dormir, aula, algum hobby, descanso, etc, para que esses
sejam horários que o programa não pode mexer sem permissão.

O usuário também insere o que deve estudar, inserindo o seu nível de dificuldade, prioridade, urgência, e opcionalmente
um horário fixo, para que o programa possa organizar os seu horário com base nessas informações, fazendo coisas como
aumentar o tempo de estudo de uma matéria difícil, colocando matérias urgentes para serem estudadas primeiro, etc.

Além disso, ele deve considerar limitações que o usuário insira, como máximo de tempo de estudo seguido, por exemplo.
A partir das tarefas a serem feitas pelo usuário, o sistema atribui pontos para cada uma dependendo dos fatores de cada
um (dificuldade, etc) e também uma meta de pontos a ser batida, que irá variar dependendo se o usuário quer uma meta mais
rígida ou leve. O usuário também poderá inserir preferência por ter sempre um tempo de pausa entre matérias e quais matérias
devem vir obrigatoriamente antes de outra.

O usuário também pode mudar a agenda ele mesmo, caso não veja como boa o suficiente para ele.

Em caso onde o usuário não registre que completou o estudo/tarefa do horário, o sistema pode recomendar uma reorganização
do horário para reinserir o perdido mais a frente no cronograma, recomendando o que remover caso seja necessário, ou
simplesmente remover a tarefa não completada da agenda.
Ao fim da semana, ele abre para inserir os horários da próxima semana e avalia se você conseguiu ou não cumprir a pontuação
semanal.

Durante o desenvolvimento, haverão dois problemas que serão os que mais gastaram energia e tempo. Banco de dados já foi um deles, mas podemos simplesmente usar CSV. Os que sobraram são:

1º) Interface Gráfica

TECNICAMENTE ela não é obrigatória, mas pô, pra esse tipo de projeto tem que ter, né?
Esse daqui possivelmente vai ser o menos pior, mas mesmo assim, algumas coisas como mostrar
o cronograma atual será difícil, e como há muitas possibilidades para o usuário, será preciso
muitas janelas possíveis. Contudo, a dificuldade desse vem do segundo desafio.

2º) Algoritmo de Organização Automática

Vamos ter que criar um sistema que organiza automático uma agenda, com base em muitas variáveis:

- Horários Reservados;
- Restrições;
- Dificuldade, que aumenta o tempo de estudo;
- Urgência, que faz a matéria vir primeiro;

Além de implementar:

- Sistema de Pontuação e Metas de Pontos;
- Verificação de Tarefas Concluidas;
- Sistema de reorganização de horário para não concluidas;
- Customização da agenda pelo usuário;

Tudo isso em Java 💀💀💀💀

O melhor que podemos para facilitar é atribuir essas funções para objetos específicos. Por exemplo, ter um objeto
que sua única função é realizar a organização automática inicial, ter outro que faz ajustes pós organização inicial,
ter outro que atribui os pontos e diz quais metas de pontos são viáveis, entre outros.

Além disso, eu considero que algumas coisas sejam tiradas da ideia em caso de não haver tempo. O que é essencial e
deve ficar será feito primeiro.
Dos ignoráveis, podem ser:

- Meta de pontuação. Não o sistema de pontos inteiro, mas só a meta.
- Restrições de que matéria deve obrigatoriamente vir primeiro que outras. O próprio usuário poderá fazer isso.
