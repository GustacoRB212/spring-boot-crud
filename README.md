# CRUD Básico de Usuários — Spring Boot

API REST simples desenvolvida para praticar os fundamentos do Spring Boot com persistência em banco de dados relacional.

## Sobre o projeto

O objetivo foi construir um CRUD funcional do zero, entendendo na prática o fluxo completo de uma aplicação Spring Boot: mapeamento de entidade com JPA, repositório, controller e configuração do banco de dados.

## Tecnologias utilizadas

- Java 17
- Spring Boot 4.0.5
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Lombok

## Endpoints

| Método | Rota           | Descrição              |
|--------|----------------|------------------------|
| POST   | `/usuarios`    | Cria um novo usuário   |
| GET    | `/usuarios`    | Lista todos os usuários|
| DELETE | `/usuarios/{id}` | Remove um usuário por id |

## Como rodar localmente

**Pré-requisitos:** Java 17+, PostgreSQL rodando localmente

1. Clone o repositório
2. Crie um banco de dados chamado `crud` no PostgreSQL
3. Ajuste as credenciais em `src/main/resources/application.properties` se necessário
4. Execute com `./mvnw spring-boot:run`

A API estará disponível em `http://localhost:8080`

## Próximos passos

- Adicionar camada de Service
- Tratamento de erros com `@ExceptionHandler`
- Validações com Bean Validation (`@NotBlank`, `@Email`)
- Endpoint de atualização (PUT)
