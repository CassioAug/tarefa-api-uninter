# **API de Gerenciamento de Tarefas**

Este projeto é uma API RESTful para gerenciamento de tarefas, desenvolvida para a atividade prática da disciplina de Desenvolvimento Web Back-end da Uninter.

## **Tecnologias Utilizadas**

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL

## **Requisitos para Rodar**

1. Ter o Java (JDK) e o Maven instalados.
2. Ter um servidor MySQL rodando (na porta 3306).
3. Criar um schema no MySQL chamado db_tarefas.
4. Configurar seu usuário e senha do MySQL no arquivo src/main/resources/application.properties.

## **Como Executar**

1. Clone este repositório.
2. Abra um terminal na pasta raiz do projeto.
3. Execute o comando: mvnw spring-boot:run.
4. A API estará disponível em http://localhost:8080.

## **Endpoints da API**

| Método | Endpoint      | Descrição                   |
| :----- | :------------ | :-------------------------- |
| POST   | /tarefas      | Cria uma nova tarefa.       |
| GET    | /tarefas      | Lista todas as tarefas.     |
| GET    | /tarefas/{id} | Busca uma tarefa por ID.    |
| PUT    | /tarefas/{id} | Atualiza uma tarefa por ID. |
| DELETE | /tarefas/{id} | Deleta uma tarefa por ID.   |

## **Nota de Segurança**

As credenciais de banco de dados utilizadas durante o desenvolvimento foram **rotacionadas**. O projeto está configurado para seguir a boa prática de não versionar segredos no código-fonte, utilizando fontes externas para carregar dados sensíveis.
