# Login Service

Este é um **microserviço de autenticação** desenvolvido em **Spring Boot**, que permite registrar usuários e realizar login utilizando **JWT (JSON Web Token)**.  

---

## Funcionalidades

- Registro de usuários com **senha criptografada** (BCrypt).  
- Login de usuários com geração de **token JWT**.  
- Proteção de endpoints para que apenas usuários autenticados acessem recursos privados.  
- Console H2 integrado para testes do banco de dados em memória.  

---

## Tecnologias Utilizadas

- Java 21  
- Spring Boot 3.5.7  
- Spring Security  
- Spring Data JPA  
- H2 Database (em memória)  
- JWT (io.jsonwebtoken)  
- Maven  

---

## Endpoints

- `POST /auth/register` – Registrar um novo usuário  
- `POST /auth/login` – Autenticar e gerar token JWT  
- `GET /h2-console` – Acessar o console H2  

> ⚠️ Para acessar os endpoints protegidos, envie o token JWT no header `Authorization: Bearer <token>`  

---

## Como Rodar

1. Clone o repositório:  
   ```bash
   git clone https://github.com/johanna0593/login-service.git
   cd login-service
