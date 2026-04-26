-- Script de criação do Banco de Dados para o Projeto To-Do CRUD

-- Criação do Banco de Dados
CREATE DATABASE todo_db;

-- Criação da tabela tarefas
CREATE TABLE tarefas (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT,
    status VARCHAR(50) NOT NULL,
    observacoes TEXT,
    data_criacao TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Inserção de dados iniciais para teste
INSERT INTO tarefas (nome, descricao, status, observacoes) VALUES 
('Estudar Java Spring', 'Finalizar o projeto do 1º bimestre', 'PENDENTE', 'Faltam os testes'),
('Configurar PostgreSQL', 'Instalar e configurar o banco local', 'CONCLUIDA', 'Tudo certo');
