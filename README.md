# Pedidos API

API REST desenvolvida em Spring Boot para gerenciamento de pedidos, permitindo cadastro, listagem e atualização de pedidos com regra de negócio para definição automática de status baseada no valor do pedido.

O projeto segue boas práticas de separação em camadas (Controller, Service, Repository) e utiliza DTOs para entrada e saída de dados.

## Tecnologias
- Java
- Spring Boot
- Spring Data JPA
- H2 Database

## Funcionalidades
- Criar pedido
- Listar pedidos
- Atualizar valor
- Definir status do pedido automaticamente com base no valor

## Endpoints

### ➕ Criar pedido
**POST** `/pedidos`

```json
{
  "nome": "Pedido Exemplo",
  "valor": 250.00
}
```

**Regras aplicadas:**
- O status do pedido é definido automaticamente no momento da criação.

**Resposta:**
- `201 Created`
- Sem corpo de resposta

### 📄 Listar pedidos
**GET** `/pedidos`

```json
  {
  "id": 1,
  "nome": "Pedido Exemplo",
  "valor": 250.00,
  "status": "APROVADO"
}
```

### ✏️ Atualizar valor do pedido
**PATCH** `/pedidos/{id}/valor`

```json
{
  "valor": 120.00
}
```
**Comportamento:**
- Atualiza o valor do pedido
- Recalcula automaticamente o status com base no novo valor

## Banco H2
- URL: http://localhost:8080/h2-console
- JDBC: jdbc:h2:mem:testdb

## 🧱 Arquitetura do Projeto

![Diagrama de Arquitetura](docs/fluxo_pedido.png)
