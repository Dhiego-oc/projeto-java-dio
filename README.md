# 🏗️ Padrões de Projeto com Spring Boot

> Desafio DIO — Explorando Padrões de Projeto na prática com Java 17 + Spring Boot 3

[![Java](https://img.shields.io/badge/Java-17-orange?logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green?logo=springboot)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.x-red?logo=apachemaven)](https://maven.apache.org/)
[![H2](https://img.shields.io/badge/H2-Database-blue)](https://www.h2database.com/)

---

## 📋 Sobre o Projeto

**Sistema de Gerenciamento de Pedidos** — uma API REST que demonstra 4 padrões clássicos do GoF (Gang of Four) integrados ao ecossistema Spring:

| Padrão | Categoria | Onde está aplicado |
|---|---|---|
| **Singleton** | Criacional | Todos os `@Service`, `@Repository` e `@Component` |
| **Builder** | Criacional | `Pedido.PedidoBuilder` — construção fluente de pedidos |
| **Strategy** | Comportamental | `PagamentoStrategy` + implementações (Pix, Cartão, Boleto) |
| **Facade** | Estrutural | `PedidoFacade` — orquestra todo o fluxo de um pedido |

---

## 🧠 Padrões de Projeto Explicados

### 1. 🔵 Singleton — via Spring IoC
Todo bean anotado com `@Service`, `@Repository` ou `@Component` é automaticamente um Singleton gerenciado pelo Spring — apenas uma instância existe no contexto da aplicação.

```java
@Service  // ← Spring garante instância única
public class ClienteService { ... }
```

### 2. 🟡 Builder
Permite construir objetos complexos (`Pedido`) de forma fluente e validada, sem construtores telescópicos.

```java
Pedido pedido = new Pedido.PedidoBuilder()
    .cliente(cliente)
    .produto(produto)
    .quantidade(2)
    .formaPagamento("PIX")
    .build();  // ← valida antes de construir
```

### 3. 🟢 Strategy
Define uma família de algoritmos de pagamento intercambiáveis. O Spring injeta todas as implementações e a `PedidoFacade` seleciona a correta em tempo de execução.

```
PagamentoStrategy (interface)
    ├── PixStrategy     → gera chave Pix aleatória
    ├── CartaoStrategy  → aplica taxa de 2,99%
    └── BoletoStrategy  → gera código de barras + vencimento
```

### 4. 🔴 Facade
`PedidoFacade` expõe um único método público (`fazerPedido`) e orquestra internamente 5 subsistemas, ocultando a complexidade do controller.

```
Controller → PedidoFacade.fazerPedido()
                 ├── ClienteService.buscarPorId()
                 ├── ProdutoService.decrementarEstoque()
                 ├── Pedido.PedidoBuilder.build()
                 ├── PagamentoStrategy.processar()
                 └── PedidoRepository.save()
```

---

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/Dhiego-oc/padroes-projeto-spring.git
cd padroes-projeto-spring

# 2. Execute
./mvnw spring-boot:run
# ou
mvn spring-boot:run

# 3. Acesse
# API:        http://localhost:8080
# H2 Console: http://localhost:8080/h2-console
#   JDBC URL: jdbc:h2:mem:pedidosdb
#   User: sa  |  Senha: (vazio)
```

---

## 📡 Endpoints da API

### 👤 Clientes

```http
GET    /clientes           → lista todos os clientes
GET    /clientes/{id}      → busca por ID
POST   /clientes           → cria cliente
PUT    /clientes/{id}      → atualiza cliente
DELETE /clientes/{id}      → remove cliente
```

**Corpo POST/PUT:**
```json
{
  "nome": "João Silva",
  "email": "joao@email.com",
  "telefone": "(92) 99999-9999"
}
```

### 📦 Produtos

```http
GET    /produtos           → lista todos os produtos
GET    /produtos/{id}      → busca por ID
POST   /produtos           → cria produto
DELETE /produtos/{id}      → remove produto
```

**Corpo POST:**
```json
{
  "nome": "Notebook Dell",
  "preco": 3499.90,
  "estoque": 10
}
```

### 🛒 Pedidos

```http
POST   /pedidos                      → cria pedido (processa pagamento)
GET    /pedidos                      → lista todos os pedidos
GET    /pedidos/{id}                 → busca pedido por ID
GET    /pedidos/cliente/{clienteId}  → pedidos de um cliente
```

**Corpo POST — o Strategy é selecionado pelo campo `formaPagamento`:**
```json
{
  "clienteId": 1,
  "produtoId": 2,
  "quantidade": 1,
  "formaPagamento": "PIX"
}
```

Valores aceitos para `formaPagamento`: `PIX`, `CARTAO`, `BOLETO`

---

## 🧪 Exemplos com cURL

```bash
# Criar pedido via PIX
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{"clienteId":1,"produtoId":1,"quantidade":1,"formaPagamento":"PIX"}'

# Criar pedido via Cartão
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{"clienteId":2,"produtoId":3,"quantidade":2,"formaPagamento":"CARTAO"}'

# Listar todos os pedidos
curl http://localhost:8080/pedidos

# Ver pedidos do cliente 1
curl http://localhost:8080/pedidos/cliente/1
```

---

## 🗂️ Estrutura do Projeto

```
src/main/java/com/dio/padroes/
├── PadroesProjetoApplication.java     ← Main
├── config/
│   ├── DataLoader.java                ← Dados de exemplo (CommandLineRunner)
│   └── GlobalExceptionHandler.java   ← Tratamento global de erros
├── controller/
│   ├── ClienteController.java
│   ├── PedidoController.java          ← Usa apenas a Facade
│   ├── PedidoRequest.java             ← DTO
│   └── ProdutoController.java
├── facade/
│   └── PedidoFacade.java              ← ★ PADRÃO FACADE
├── model/
│   ├── Cliente.java
│   ├── Pedido.java                    ← ★ PADRÃO BUILDER (inner class)
│   ├── Produto.java
│   └── StatusPedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── PedidoRepository.java
│   └── ProdutoRepository.java
├── service/
│   ├── ClienteService.java            ← ★ PADRÃO SINGLETON
│   └── ProdutoService.java            ← ★ PADRÃO SINGLETON
└── strategy/
    ├── PagamentoStrategy.java         ← ★ PADRÃO STRATEGY (interface)
    └── impl/
        ├── BoletoStrategy.java
        ├── CartaoStrategy.java
        └── PixStrategy.java
```

---

## 🛠️ Tecnologias

- **Java 17**
- **Spring Boot 3.2.5** (Web, Data JPA, Validation)
- **H2 Database** (banco em memória para desenvolvimento)
- **Maven**

---

## 👨‍💻 Autor

Feito por **Dhiego** como parte do bootcamp da [DIO](https://www.dio.me/).

[![GitHub](https://img.shields.io/badge/GitHub-Dhiego--oc-black?logo=github)](https://github.com/Dhiego-oc)
