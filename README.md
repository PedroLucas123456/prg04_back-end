# PRG04 Backend - Etapa inicial (GET)

Projeto inicial Spring Boot para estudo, usando Java, Spring Web, Spring Data JPA e PostgreSQL.
Nesta etapa, o controller contém somente endpoints `@GetMapping`, pois POST, PUT e DELETE ainda não foram estudados.

## Endpoints disponíveis
- `GET http://localhost:8080/produtos` - listar produtos
- `GET http://localhost:8080/produtos/{id}` - buscar produto pelo ID

## Configuração
1. Crie um banco PostgreSQL chamado `prg04_db`.
2. Edite `src/main/resources/application.properties` e coloque a senha do seu PostgreSQL.
3. Execute a aplicação com `mvn spring-boot:run` ou `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
4. Importe `postman/PRG04-Produtos.postman_collection.json` na extensão oficial do Postman para VS Code.

