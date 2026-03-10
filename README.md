# Movieflix - API de Gerenciamento de Filmes

O **Movieflix** é uma API RESTful desenvolvida em **Java** com **Spring Boot** para o gerenciamento de um catálogo de filmes, categorias e plataformas de streaming. A aplicação conta com autenticação baseada em **JWT (JSON Web Token)** e controle de acesso, permitindo que usuários cadastrados gerenciem seus catálogos de forma segura.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Data JPA** (Persistência de dados)
- **Spring Security** (Autenticação e Autorização)
- **JWT (java-jwt)** (Segurança baseada em tokens)
- **PostgreSQL** (Banco de dados relacional)
- **Flyway** (Migrações do banco de dados)
- **MapStruct** (Mapeamento de DTOs)
- **Lombok** (Produtividade no desenvolvimento)
- **Docker & Docker Compose** (Containerização do banco de dados)
- **SpringDoc OpenAPI (Swagger)** (Documentação da API)

## 🏗️ Estrutura do Projeto

O projeto segue a arquitetura padrão do Spring Boot, organizada da seguinte forma:

- `controller`: Endpoints da API.
- `service`: Camada de lógica de negócio.
- `repository`: Interfaces para comunicação com o banco de dados.
- `model`: Entidades de domínio.
- `dto`: Objetos de transferência de dados (Request/Response).
- `mapper`: Interfaces MapStruct para conversão entre Entidades e DTOs.
- `security`: Configurações de segurança, filtros e gerenciamento de tokens.
- `exception`: Manipulação global de erros e exceções customizadas.
- `resources/db/migration`: Scripts SQL do Flyway para versionamento do banco.

## 🛠️ Como Executar o Projeto

### Pré-requisitos

- Java 21 instalado.
- Docker e Docker Compose instalados.
- Maven (ou utilizar o `mvnw` incluso no projeto).

### Passo a Passo

1. **Clonar o repositório:**
   ```bash
   git clone <url-do-repositorio>
   cd Movieflix
   ```

2. **Configurar as variáveis de ambiente:**
   Crie um arquivo `.env` na raiz do projeto (ou configure as variáveis no seu ambiente) com as seguintes chaves:
   ```env
   DB_PASSWORD=sua_senha_do_banco
   JWT_SECRET=seu_segredo_jwt
   ```

3. **Subir o banco de dados via Docker:**
   ```bash
   docker-compose up -d
   ```

4. **Executar a aplicação:**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Acessar a documentação (Swagger):**
   Após iniciar, a documentação interativa da API estará disponível em:
   `http://localhost:8080/swagger-ui/index.html`

## 🔐 Endpoints Principais

### Autenticação (`/auth`)
- `POST /auth/register`: Cadastro de novo usuário.
- `POST /auth/login`: Autenticação e geração de token JWT.

### Filmes (`/movies`)
- `GET /movies`: Lista todos os filmes.
- `GET /movies/{id}`: Detalhes de um filme específico.
- `POST /movies`: Cadastra um novo filme (Requer autenticação).
- `PUT /movies/{id}`: Atualiza um filme existente (Requer autenticação).
- `DELETE /movies/{id}`: Remove um filme (Requer autenticação).

### Categorias (`/categories`) e Streaming (`/streaming`)
- Endpoints similares para gerenciamento de categorias e plataformas de streaming.

## 📝 Notas
- O banco de dados PostgreSQL roda na porta `5433` conforme definido no `docker-compose.yaml`.
- O Flyway executará as migrações automaticamente ao iniciar a aplicação pela primeira vez.

---
Desenvolvido por [Pedro Molon](https://github.com/pedromolon)
