# Locadora VHS API

Projeto desenvolvido para a disciplina de Linguagem de Programação II. Minha API tem como tema uma Locadora de Fitas VHS.

## Tecnologias

- Java
- Maven
- SQLite
- Json
- HttpServer

## Estrutura

src/main/java

- controller
- repository
- model
- database

## Executar

```bash
mvn clean compile
mvn exec:java
```

Servidor:

http://localhost:8080

## Endpoints

### Clientes

POST /clientes

GET /clientes

GET /clientes/{id}

PUT /clientes/{id}

DELETE /clientes/{id}

GET /clientes/{id}/locacoes

### Fitas

POST /fitas

GET /fitas

GET /fitas/{id}

PUT /fitas/{id}

DELETE /fitas/{id}

### Categorias

POST /categorias

GET /categorias

### Relacionamento Fita/Categoria

POST /fitas/{fitaId}/categorias/{categoriaId}

GET /fitas/{fitaId}/categorias

### Locações

POST /locacoes

GET /locacoes

## Relacionamentos

### One-To-Many

Cliente → Locação

### Many-To-Many

FitaVHS ↔ Categoria

## Diagramas UML + Banco de Dados

![Diagramas](DiagramasAPIVhs.png)