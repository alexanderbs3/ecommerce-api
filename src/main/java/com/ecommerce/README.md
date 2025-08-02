# 🛒 E-commerce API

Esta é uma API RESTful para um sistema de e-commerce simples, desenvolvida com **Spring Boot**. Ela possui autenticação via **JWT** e **Basic Auth**, controle de usuários por perfil (cliente/admin), e endpoints protegidos conforme o nível de acesso.

## 🔐 Funcionalidades de Segurança

- Registro de usuários com senha criptografada (`BCrypt`)
- Autenticação por **JWT**
- **Basic Auth** ativado para testes e acesso rápido
- Filtros de autorização com `@PreAuthorize`
- Criação automática de usuários padrão (`admin@test.com`, `cliente@test.com`)

---

## ✅ Funcionalidades Disponíveis

### 🔑 Autenticação

- `POST /api/usuarios/registrar` — Registro de novos usuários
- `GET /api/auth/info` — Verificação de autenticação atual

### 👥 Usuários

- `GET /api/usuarios` — Listar todos os usuários (autenticado)
- `GET /api/usuarios/{id}` — Buscar usuário por ID
- `GET /api/usuarios/perfil` — Ver perfil do usuário autenticado

### 📦 Produtos

- `GET /api/produtos` — Listar todos os produtos
- `GET /api/produtos/{id}` — Buscar produto por ID
- `GET /api/produtos/gerenciar` — Gerenciar produtos (**ADMIN**)

### 📊 Dashboard

- `GET /api/dashboard/home` — Acesso comum para usuários autenticados
- `GET /api/dashboard/cliente` — Acesso para usuários com `ROLE_CLIENTE`
- `GET /api/dashboard/admin` — Acesso para usuários com `ROLE_ADMIN`

---

## 🧪 Usuários Padrão

Na primeira execução, dois usuários são criados automaticamente:

| Nome            | Email              | Senha    | Role     |
|-----------------|--------------------|----------|----------|
| Cliente Teste   | cliente@test.com   | 123456   | CLIENTE  |
| Admin Teste     | admin@test.com     | admin    | ADMIN    |

---

## 🧰 Tecnologias Utilizadas

- Java 17+
- Spring Boot 3+
- Spring Security
- Spring Data JPA
- JWT (JSON Web Token)
- Lombok
- H2 Database (ou PostgreSQL)
- Jakarta Bean Validation

---

## ▶️ Como Rodar

1. **Clone o projeto:**

```bash
git clone https://github.com/seu-usuario/ecommerce-api.git
cd ecommerce-api
