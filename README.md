# Mini Autorizador

Este projeto é uma implementação de um **sistema de autorização de transações** em Java com Spring Boot.  
Ele simula como funciona a análise de compras feitas com cartões de benefício (como vale-refeição).

---

## 🎯 O que o sistema faz
Com ele, você pode:

1. **Criar cartões**
  - Cada cartão começa com **R$ 500,00 de saldo inicial**.
  - Você define o número do cartão (16 dígitos) e a senha.

2. **Consultar saldo**
  - Ver quanto ainda resta no cartão.

3. **Autorizar transações**
  - Debitar valores do saldo, desde que:
    - O cartão exista
    - A senha esteja correta
    - O saldo seja suficiente

Se alguma regra não for respeitada, o sistema retorna o motivo (saldo insuficiente, senha inválida ou cartão inexistente).

---

## 🔒 Segurança e confiabilidade
- As **senhas** dos cartões são guardadas de forma segura usando **hash (BCrypt)**, não em texto puro.
- O projeto usa um mecanismo chamado **Optimistic Locking**:  
  isso garante que duas compras simultâneas **nunca deixem o saldo negativo**.

Exemplo: se duas pessoas tentarem gastar R$ 300,00 ao mesmo tempo em um cartão com R$ 500,00, apenas uma transação será confirmada. A outra falhará com “saldo insuficiente”.

---

## ⚙️ Como rodar o projeto

### 1. Suba o banco MySQL com Docker
```bash
docker compose -f docker/docker-compose.yml up -d
```

### 2. Rode a aplicação
Se você tiver Maven instalado:
```bash
mvn spring-boot:run
```

Ou, se preferir, use o Maven Wrapper (`./mvnw`):
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

---

## 🌐 Endpoints principais

### Criar cartão
```
POST /cartoes
Body:
{
  "numeroCartao": "6549873025634501",
  "senha": "1234"
}
```
Resposta (201):
```json
{ "numeroCartao": "6549873025634501", "senha": "1234" }
```

---

### Consultar saldo
```
GET /cartoes/6549873025634501
```
Resposta (200):
```
500.00
```

---

### Autorizar transação
```
POST /transacoes
Body:
{
  "numeroCartao": "6549873025634501",
  "senhaCartao": "1234",
  "valor": 10.00
}
```
Resposta (201):
```
OK
```

Se algo der errado:
- `422 CARTAO_INEXISTENTE`
- `422 SENHA_INVALIDA`
- `422 SALDO_INSUFICIENTE`

---

## 🧪 Testes
O projeto já vem com testes automatizados que:
- Validam as regras de negócio
- Simulam transações simultâneas para garantir que o saldo nunca fica negativo

Para rodar:
```bash
mvn test
```

---

## 📌 Decisões de projeto
- **DDD / Arquitetura Hexagonal**: a regra de negócio (cartão, transações) está isolada do banco e da API.
- **Flyway**: controla a criação do banco de dados.
- **Optimistic Locking**: protege contra inconsistências em operações concorrentes.
- **Testcontainers**: usado nos testes de integração com MySQL real.

---
