# 🎬 Movieflix

[![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-brightgreen?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![Docker](https://img.shields.io/badge/Docker-Container-blue?style=for-the-badge&logo=docker)](https://www.docker.com/)

O **Movieflix** é uma API REST moderna desenvolvida para a gestão de um catálogo de filmes, categorias e plataformas de streaming. O projeto foca em fornecer uma base sólida para sistemas de entretenimento, utilizando as versões mais recentes do ecossistema Java.

---

## 🚀 Tecnologias e Ferramentas

O projeto utiliza uma stack tecnológica atualizada:

* **Linguagem:** Java 21 (LTS)
* **Framework:** Spring Boot 4.0.2
* **Persistência & ORM:** Spring Data JPA e Hibernate
* **Banco de Dados:** PostgreSQL (Produção/Dev) e H2 Database (Testes)
* **Migrações de Banco:** Flyway
* **Segurança:** Spring Security com JWT
* **Mapeamento de Objetos:** MapStruct e Lombok
* **Conteinerização:** Docker e Docker Compose

---

## 🛠️ Funcionalidades Principais

* **Gestão de Catálogo:** CRUD completo de filmes, com metadados e categorização.
* **Plataformas de Streaming:** Gerenciamento de onde os títulos estão disponíveis.
* **Padronização de Erros:** Respostas de erro limpas e previsíveis.
* **Evolução de Banco de Dados:** Controle de versão de tabelas com Flyway.

### 🛡️ Segurança com JWT (Stateless)
O projeto implementa uma camada robusta de segurança:
* **Autenticação via JWT:** Tokens seguros para autenticação sem estado.
* **Proteção de Endpoints:** Controle de acesso granular baseado em funções de usuário.
* **Criptografia:** Armazenamento seguro de senhas com BCrypt.

---

## 📂 Arquitetura do Projeto

O projeto segue a **Arquitetura em Camadas**, garantindo separação de responsabilidades:

1.  **Controller:** Porta de entrada para validação de entrada e orquestração HTTP.
2.  **Service:** Onde residem as regras de negócio.
3.  **Repository:** Abstração de acesso ao banco via interfaces JPA.
4.  **DTO/Mapper:** Garantem que as entidades de banco não sejam expostas diretamente.

---

## ⚙️ Como Executar o Projeto

### Pré-requisitos
* Docker e Docker Compose instalados.
* JDK 21 ou superior.

### Passo a Passo

1. **Clone o repositório:**
```bash
git clone https://github.com/PedroMolon/MovieFlix.git
cd MovieFlix
```

2. **Inicie os serviços com Docker Compose:**
```bash
docker-compose up -d
```

3. **Execute a aplicação:**
```bash
./mvnw spring-boot:run
```

---

## 📝 Documentação da API (Endpoints Principais)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/auth/login` | Autenticação de usuário e geração de token |
| `GET` | `/movies` | Listagem de todos os filmes |
| `GET` | `/categories` | Listagem de categorias |
| `GET` | `/streaming` | Listagem de plataformas |

---

## 👨‍💻 Autor

Desenvolvido com ☕ por **Pedro Molon**.
Conecte-se comigo no [LinkedIn](https://www.linkedin.com/in/pedromolon/) ou veja outros projetos no meu [GitHub](https://github.com/PedroMolon).
