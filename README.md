# Spring Boot API com Autenticação JWT e Recurso de Tópicos

## Descrição

Essa é uma API simples desenvolvida com Spring Boot que oferece autenticação via JWT e um recurso de tópicos.

## Endpoints

* **POST /auth**: Autenticação de usuário com email e senha. Retorna um token de autenticação.
* **GET /topicos**: Lista de tópicos.
* **GET /topicos/{id}**: Detalhes de um tópico.
* **POST /topicos**: Criação de um novo tópico (requer autenticação).
* **PUT /topicos/{id}**: Atualização de um tópico (requer autenticação).
* **DELETE /topicos/{id}**: Exclusão de um tópico (requer autenticação como ROLE_ADMIN).

## Usuários pré-cadastrados

* **user@example.com** / **senha** (ROLE_USER)
* **admin@example.com** / **admin** (ROLE_ADMIN)

## Como rodar a API

1. Clone o repositório.
2. Execute o comando `mvn spring-boot:run` para iniciar a API.
3. Acesse a API via `http://localhost:8080`.

## Observações

* A autenticação é feita via JWT, portanto é necessário enviar o token de autenticação nos headers das requisições.
* A API utiliza o padrão de segurança Spring Security.