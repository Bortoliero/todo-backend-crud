# Projeto To-Do CRUD (Backend)

Este projeto é uma aplicação de gerenciamento de tarefas desenvolvida para a disciplina de **Laboratório de Desenvolvimento Multiplataforma (6º DSM)** da Fatec Franca.

## 🚀 Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3.2.5**
- **PostgreSQL**
- **Spring Data JPA**
- **Lombok**
- **JUnit 5 & MockMvc** (Testes)

## 📋 Entidade Tarefa
A entidade principal possui os seguintes campos:
- `id`: Identificador único (Serial)
- `nome`: Nome da tarefa (Obrigatório)
- `descricao`: Detalhes da tarefa
- `status`: Estado atual (ex: PENDENTE, EM_ANDAMENTO, CONCLUIDA)
- `observacoes`: Notas adicionais
- `dataCriacao`: Data de registro (automática)
- `dataAtualizacao`: Data da última alteração (automática)

## 🛠️ Como Executar

### 1. Configuração do Banco de Dados
O script SQL para criação do banco e da tabela está localizado em `database_script.sql`.
Certifique-se de ter o PostgreSQL rodando e as credenciais configuradas no arquivo `src/main/resources/application.properties`.

### 2. Rodar a Aplicação
Você pode rodar a aplicação usando o Maven:
```bash
./mvnw spring-boot:run
```

### 3. Executar Testes
Para rodar os testes unitários e de integração:
```bash
./mvnw test
```

## 🔌 Endpoints da API
- `GET /api/tarefas`: Lista todas as tarefas.
- `GET /api/tarefas/{id}`: Busca uma tarefa por ID.
- `POST /api/tarefas`: Cria uma nova tarefa.
- `PUT /api/tarefas/{id}`: Atualiza uma tarefa existente.
- `DELETE /api/tarefas/{id}`: Remove uma tarefa.

---
**Desenvolvido para fins acadêmicos - 1º Bimestre/2026**
