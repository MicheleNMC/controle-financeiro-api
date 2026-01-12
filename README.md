# Controle Financeiro API

API REST desenvolvida em Java com Spring Boot para controle de receitas e despesas.

---

## 🚀 Tecnologias utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- H2 Database

---

## 📌 Funcionalidades
- Cadastro de receitas
- Cadastro de despesas
- Listagem de receitas e despesas
- Relatórios financeiros por mês e ano
- Cálculo de saldo mensal

---

## 🔗 Endpoints

### Receitas
- GET /receitas
- POST /receitas

### Despesas
- GET /despesas
- POST /despesas

### Relatórios
- GET /relatorios/receitas/{ano}/{mes}
- GET /relatorios/despesas/{ano}/{mes}
- GET /relatorios/saldo/{ano}/{mes}

---

## ▶ Como executar o projeto

```bash
mvn spring-boot:run
