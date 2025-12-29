# 📦 Sistema de Gerenciamento de Pedidos (Microservices + Kafka)

Este projeto demonstra uma **arquitetura de microsserviços orientada a eventos**, utilizando **Spring Boot**, **Apache Kafka** e **MongoDB**, com comunicação assíncrona baseada em eventos.

A aplicação é composta por **3 serviços independentes**:

- **order** → Criação de pedidos e publicação de eventos
- **processing** → Processamento e persistência dos pedidos
- **print** → Simulação de impressão/log dos pedidos

---

## 🧩 Visão Geral da Arquitetura

```
┌──────────┐      POST /orders       ┌──────────────┐
│  Client  │ ─────────────────────▶ │ Order Service │
└──────────┘                         └───────┬──────┘
                                             │
                                             │ OrderCreatedEvent
                                             ▼
                                       ┌───────────┐
                                       │   Kafka   │  Topic: orders
                                       └────┬─────┬┘
                          ┌─────────────────|     |────────────────────┐
                          ▼                                            ▼
              ┌────────────────────┐                    ┌────────────────────┐
              │ Processing Service │                    │   Print Service    │
              │ (MongoDB)          │                    │ (Logs)             │
              └────────────────────┘                    └────────────────────┘
```

---

## 🔧 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot**
- **Spring Kafka**
- **Apache Kafka (KRaft)**
- **MongoDB**
- **Docker & Docker Compose**
- **Kafka UI**

---

## 📂 Estrutura do Projeto

```
.
├── order/
├── processing/
├── print/
└── docker-compose.yml
```

Cada serviço possui seu próprio build, ciclo de vida e responsabilidade.

---

## 🚀 Serviço ORDER

### 🎯 Responsabilidade

- Expor API REST para criação de pedidos
- Gerar um `OrderCreatedEvent`
- Publicar o evento no Kafka

### 🌐 Endpoint

**Criar pedido**

```
POST http://localhost:8081/orders
Content-Type: application/json
```

**Payload (exemplo):**
```json
{
  "customer": "João",
  "items": [
    { "product": "Notebook", "qty": 1 },
    { "product": "Mouse", "qty": 2 }
  ]
}
```

### 🔄 Fluxo Interno

1. Controller recebe o payload
2. `OrderService` cria um `Order`
3. Evento `OrderCreatedEvent` é gerado
4. Evento é publicado no tópico **orders**

### 📦 Kafka

- **Tópico:** `orders`
- **Partitions:** 3
- **Replicas:** 1
- **Chave da mensagem:** `orderId`

---

## ⚙️ Serviço PROCESSING

### 🎯 Responsabilidade

- Consumir eventos de pedidos
- Persistir os dados no MongoDB

### 📥 Consumo Kafka

- **Tópico:** `orders`
- **Consumer Group:** `processing-group`

Cada mensagem é processada **uma vez por grupo**, garantindo independência em relação a outros serviços.

### 🗄️ Persistência

- **Banco:** MongoDB
- **Database:** `orders-db`
- **Collection:** `orders`

### 🧾 Documento Persistido

```json
{
  "_id": "uuid-do-pedido",
  "payload": { ... }
}
```

---

## 🖨️ Serviço PRINT

### 🎯 Responsabilidade

- Consumir eventos de pedidos
- Simular impressão/log do pedido

### 📥 Consumo Kafka

- **Tópico:** `orders`
- **Consumer Group:** `print-group`

### 📄 Comportamento

Os dados do pedido são apenas exibidos em log:

```
Print order <orderId>
Payload: {...}
```

Esse serviço representa integrações externas como:
- Impressoras
- Sistemas legados
- Webhooks

---

## 🐳 Docker Compose

O ambiente completo pode ser iniciado com:

```bash
docker-compose up --build
```

### 🧱 Serviços Disponíveis

| Serviço        | Porta | Descrição |
|---------------|-------|-----------|
| Kafka         | 9092  | Broker Kafka |
| Kafka UI      | 8080  | Interface Web Kafka |
| MongoDB       | 27017 | Banco de dados |
| Order API     | 8081  | API REST |
| Processing    | —     | Consumer + MongoDB |
| Print         | —     | Consumer + Logs |

### 🖥️ Kafka UI

Acesse:
```
http://localhost:8080
```

Permite visualizar:
- Tópicos
- Mensagens
- Consumer Groups

---

## 🔐 Garantias e Boas Práticas

- Comunicação **assíncrona**
- **Baixo acoplamento** entre serviços
- **Escalabilidade** por consumer group
- Chave de mensagem garante **ordenação por pedido**

---

## 📈 Possíveis Evoluções

- Schema Registry (Avro / Protobuf)
- DLQ (Dead Letter Queue)
- Retry com Backoff
- Observabilidade (Prometheus + Grafana)
- Autenticação (OAuth2)
- Idempotência no consumer

---

## ✅ Conclusão

Este projeto é um **exemplo didático e prático** de arquitetura orientada a eventos com Kafka, ideal para estudos, POCs e base para sistemas distribuídos reais.

Se quiser, posso:
- Criar diagramas C4
- Adicionar DLQ e Retry
- Evoluir para produção (security, observability)
- Refatorar para Clean Architecture

🚀

