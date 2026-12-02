-- ============================================================
-- BIBLIOTECA - Banco de dados PostgreSQL
-- ============================================================
--
-- COMO UTILIZAR (pgAdmin):
-- * Abra o pgAdmin e conecte ao seu servidor PostgreSQL.
-- * Abra o Query Tool conectado ao banco "postgres".
-- * Execute SOMENTE o comando da DATABASE para criar o banco.
-- * No painel Databases, clique com o botao direito em "biblioteca"
--   e abra um novo Query Tool conectado ao banco "biblioteca".
-- * Execute todo o conteudo das TABELAS.
--
-- =======================================
-- CRIA DATABASE:
-- =======================================

CREATE DATABASE biblioteca;

-- =======================================
-- CRIA USUARIO DE LOGIN:
-- =======================================

CREATE TABLE usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha_hash CHAR(64) NOT NULL
);

INSERT INTO usuario (nome, login, senha_hash) VALUES
('Administrador', 'admin', encode(sha256('admin'::bytea), 'hex'));

-- =======================================
-- CRIA TABELAS:
-- =======================================

CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL
);
-- =======================================

CREATE TABLE livros (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(150) NOT NULL
);
-- =======================================

CREATE TABLE emprestimos (
    id SERIAL PRIMARY KEY,
    usuario_id INTEGER NOT NULL,
    livro_id INTEGER NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_devolucao DATE,
    status VARCHAR(20) NOT NULL,

CONSTRAINT fk_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
CONSTRAINT fk_livro FOREIGN KEY (livro_id) REFERENCES livros(id)
);
-- =======================================
