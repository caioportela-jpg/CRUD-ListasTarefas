# CRUD
Este projeto implementa um sistema simples de gerenciamento de tarefas no console, utilizando a linguagem Java. O objetivo principal é demonstrar a aplicação de boas práticas de POO, como a separação em camadas (Model, Repository, Service, App) e o Princípio da Responsabilidade Única.
As tarefas são armazenadas em memória (usando ArrayList) e o sistema oferece um menu de operações CRUD (Criar, Listar, Atualizar, Excluir).

Linguagem: Java JDK 25
API de Data/Hora: java.time.LocalDate
O projeto segue rigorosamente a estrutura de pacotes solicitada:
src/
 └── main/
      └── java/
           ├── model/
           │    └── Tarefa.java         (Entidade de Dados)
           ├── repository/
           │    └── TarefaRepository.java (Acesso a Dados/Persistência em memória)
           ├── service/
           │    └── TarefaService.java    (Lógica de Negócios/Validação)
           └── app/
                └── Main.java             (Interface de Usuário/Menu de Console)

Navegue até o diretório src/main/java e compile os arquivos.
Execução atráves do arquivo Main.java
