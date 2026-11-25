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
rígida ou leve.

Em caso onde o usuário não registre que completou o estudo/tarefa do horário, o sistema pode recomendar uma reorganização
do horário para reinserir o perdido mais a frente no cronograma, recomendando o que remover caso seja necessário, ou
simplesmente remover a tarefa não completada da agenda.
Ao fim da semana, ele abre para inserir os horários da próxima semana e avalia se você conseguiu ou não cumprir a pontuação
semanal.

Provavelmente, durante o desenvolvimento, haverão três coisas que serão os desafios principais, e eu vou colocar aqui sobre eles:

1º) Interface Gráfica

TECNICAMENTE ela não é obrigatória, mas pô, pra esse tipo de projeto tem que ter, né?
Esse daqui possivelmente vai ser o menos pior, então não tem muito o que escrever disso aqui 
pois a dificuldade dele vem do segundo desafio.

2º) Banco de Dados

Como vamos armazenar informações que precisam ficar preservadas após fechar o aplicativo, precisamos
usar algum tipo de banco de dados e fazer o programa trabalhar por cima deles, pois são neles que vão ser
guardados o cronograma completo, informações de pontos, etc. Então isso vai ser onde todas as
informações usadas devem ficar!

3º) Algoritmo de Organização

Vamos ter que criar um sistema que organiza automático, com base em informações de cada horário, horários fixos,
além de atribuir pontuação e metas de ponto. Tudo isso em Java 💀💀💀💀

O melhor que podemos para facilitar é atribuir essas funções para objetos específicos. Por exemplo, ter um objeto
que sua única função é realizar a organização automática inicial, ter outro que faz ajustes pós organização inicial,
ter outro que atribui os pontos e diz quais metas de pontos são viáveis, entre outros.
