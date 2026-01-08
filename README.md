# Pedidos API

API REST simples desenvolvida com Spring Boot para gerenciamento de pedidos.

## Tecnologias
- Java
- Spring Boot
- Spring Data JPA
- H2 Database

## Funcionalidades
- Criar pedido
- Listar pedidos
- Atualizar valor e status do pedido

## Endpoints

### Criar pedido
POST /pedidos

### Listar pedidos
GET /pedidos

### Atualizar valor do pedido
PATCH /pedidos/{id}/valor

## Banco H2
- URL: http://localhost:8080/h2-console
- JDBC: jdbc:h2:mem:testdb
