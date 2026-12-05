# Baozi Store - API REST

API REST simples para controle de **clientes, produtos e pedidos** da Baozi Store (loja de pãozinho chinês).
Trabalho da disciplina **Desenvolvimento Web Back-End** (UNINTER).

**Tecnologias:** Java 17, Spring Boot 3, Spring Data JPA, MySQL (ou H2), Maven, Postman.

## Como executar

### Opção 1 - MySQL (padrão)
1. Tenha o MySQL rodando em `localhost:3306`.
2. Ajuste usuário/senha em `src/main/resources/application.properties` (ou use as variáveis `DB_USER` e `DB_PASSWORD`).
3. Execute: `mvn spring-boot:run`

O banco `baozi_store` e as tabelas `cliente`, `produto` e `pedido` são criados automaticamente.

### Opção 2 - H2 (sem instalar nada)
`mvn spring-boot:run -Dspring-boot.run.profiles=h2`

A API sobe em `http://localhost:8080`.

## Endpoints

| Método | URL | Descrição |
|---|---|---|
| POST | /clientes | Criar cliente |
| GET | /clientes | Listar todos |
| GET | /clientes/{id} | Consultar por ID |
| PUT | /clientes/{id} | Atualizar (opcional) |
| DELETE | /clientes/{id} | Apagar |

Os mesmos 5 endpoints existem para `/produtos` e `/pedidos`.

### Exemplos de JSON
Cliente: `{ "nome": "Paulo1234567" }` (a data `clienteDesde` é preenchida automaticamente se omitida)

Produto: `{ "nome": "Baozi de Carne", "preco": 8.50, "estoque": true }`

Pedido: `{ "clienteId": 1, "produtoId": 1, "quantidade": 5 }`

## Regras
- Pedido com cliente ou produto inexistente retorna **404**.
- Pedido de produto sem estoque (`estoque = false`) retorna **400**.
- Apagar cliente/produto que já está em um pedido retorna **409**.

## Estrutura
```
com.baozi.store
├── model        (Cliente, Produto, Pedido)
├── repository   (ClienteRepository, ProdutoRepository, PedidoRepository)
├── controller   (ClienteController, ProdutoController, PedidoController)
└── dto          (PedidoRequest)
```

A coleção do Postman está em `postman/BaoziStore.postman_collection.json`.
