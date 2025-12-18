
# 📌MoneyRegister Backend

API REST para gerenciamento de transações financeiras, desenvolvida com Spring Boot e integrada a SQL Server.

Este projeto faz parte de um sistema completo com frontend em Angular, focado em boas práticas, arquitetura em camadas e persistência real de dados.

## 🚀 Tecnologias Utilizadas

Java 17

Spring Boot

Spring Data JPA (Hibernate)

Maven

SQL Server

REST API

Postman (testes)

## 🧱 Arquitetura

O projeto segue uma arquitetura em camadas:

controller → service → repository → database


Controller: expõe os endpoints REST

Service: regras de negócio

Repository: acesso a dados com JPA

Entity: mapeamento da tabela no banco

## ⚙️ Configuração do Ambiente
### 1️⃣ Pré-requisitos

Java 17+

Maven

SQL Server em execução

### 2️⃣ Banco de Dados

Crie um banco de dados no SQL Server:

CREATE DATABASE MoneyRegister;

### 3️⃣ Configuração

Crie o arquivo:

src/main/resources/application.properties


Baseado no exemplo:

application-example.properties

### ▶️ Executando o Projeto
mvn spring-boot:run


A aplicação será iniciada em:

http://localhost:8080

📡 Endpoints da API
🔹 Listar transações
GET /transactions

🔹 Criar transação
POST /transactions

{
  "description": "Salário",
  "price": 3500,
  "category": "Renda",
  "date": "2025-01-10",
  "type": "entrada"
}

🔹 Atualizar transação
PUT /transactions/{id}

🔹 Deletar transação
DELETE /transactions/{id}

## 🧪 Testes

Os endpoints foram testados utilizando Postman.

## 🔗 Integração com Frontend

Este backend é consumido por uma aplicação frontend desenvolvida em Angular, responsável pela interface, paginação e filtros.


## 👨‍💻 Autor

Bruno Henrique
Desenvolvedor em formação, com foco em Java, Spring Boot e Angular.

### 🔗[LinkedIn](https://www.linkedin.com/in/bruno-henrique98/)
### 🔗 [GitHub](https://github.com/BrunooHms)
