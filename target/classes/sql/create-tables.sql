-- =============================================================
-- GestAcad - Gestão de Atividades Acadêmicas
-- Script de criação do banco de dados
-- Banco: PostgreSQL
-- Host: localhost | Porta: 5432 | DB: postgres
-- Usuário: postgres | Senha: postgres
-- =============================================================

-- Remover tabelas existentes (ordem inversa das dependências)
DROP TABLE IF EXISTS nota      CASCADE;
DROP TABLE IF EXISTS atividade CASCADE;
DROP TABLE IF EXISTS disciplina CASCADE;
DROP TABLE IF EXISTS aluno     CASCADE;

-- =============================================================
-- 1. ALUNO
-- =============================================================
CREATE TABLE aluno (
    id         BIGSERIAL    PRIMARY KEY,
    nome       VARCHAR(150) NOT NULL,
    matricula  VARCHAR(20)  NOT NULL UNIQUE,
    email      VARCHAR(150),
    curso      VARCHAR(100)
);

COMMENT ON TABLE  aluno            IS 'Cadastro de alunos matriculados';
COMMENT ON COLUMN aluno.matricula  IS 'Número de matrícula único do aluno';

-- =============================================================
-- 2. DISCIPLINA
-- =============================================================
CREATE TABLE disciplina (
    id            BIGSERIAL    PRIMARY KEY,
    nome          VARCHAR(150) NOT NULL,
    codigo        VARCHAR(20)  UNIQUE,
    professor     VARCHAR(150),
    carga_horaria INTEGER
);

COMMENT ON TABLE  disciplina IS 'Cadastro de disciplinas ofertadas';

-- =============================================================
-- 3. ATIVIDADE
-- =============================================================
CREATE TABLE atividade (
    id             BIGSERIAL      PRIMARY KEY,
    titulo         VARCHAR(200)   NOT NULL,
    descricao      VARCHAR(1000),
    tipo           VARCHAR(20)    CHECK (tipo IN ('TRABALHO','PROVA','SEMINARIO','PROJETO')),
    data_entrega   DATE,
    valor_maximo   NUMERIC(5, 2),
    disciplina_id  BIGINT         REFERENCES disciplina(id) ON DELETE SET NULL
);

COMMENT ON TABLE  atividade       IS 'Atividades avaliativas (provas, trabalhos, seminários, projetos)';
COMMENT ON COLUMN atividade.tipo  IS 'TRABALHO | PROVA | SEMINARIO | PROJETO';

CREATE INDEX idx_atividade_disciplina ON atividade(disciplina_id);

-- =============================================================
-- 4. NOTA
-- =============================================================
CREATE TABLE nota (
    id           BIGSERIAL     PRIMARY KEY,
    valor        NUMERIC(5, 2) NOT NULL CHECK (valor >= 0 AND valor <= 10),
    observacao   VARCHAR(500),
    aluno_id     BIGINT        NOT NULL REFERENCES aluno(id)     ON DELETE CASCADE,
    atividade_id BIGINT        NOT NULL REFERENCES atividade(id) ON DELETE CASCADE,
    CONSTRAINT uq_nota_aluno_atividade UNIQUE (aluno_id, atividade_id)
);

COMMENT ON TABLE nota IS 'Notas lançadas por aluno/atividade';

CREATE INDEX idx_nota_aluno     ON nota(aluno_id);
CREATE INDEX idx_nota_atividade ON nota(atividade_id);

-- =============================================================
-- DADOS DE EXEMPLO (opcional — remova se não precisar)
-- =============================================================

INSERT INTO aluno (nome, matricula, email, curso) VALUES
    ('Ana Paula Souza',    '2024001', 'ana.souza@email.com',    'Análise e Desenvolvimento de Sistemas'),
    ('Bruno Lima',         '2024002', 'bruno.lima@email.com',   'Ciência da Computação'),
    ('Carla Mendes',       '2024003', 'carla.mendes@email.com', 'Sistemas de Informação'),
    ('Diego Fernandes',    '2024004', 'diego.f@email.com',      'Análise e Desenvolvimento de Sistemas'),
    ('Eduarda Rodrigues',  '2024005', 'edu.rod@email.com',      'Engenharia de Software');

INSERT INTO disciplina (nome, codigo, professor, carga_horaria) VALUES
    ('Programação Orientada a Objetos', 'POO001', 'Prof. Carlos Alves',    60),
    ('Banco de Dados',                  'BD002',  'Prof. Marina Santos',   60),
    ('Engenharia de Software',          'ES003',  'Prof. Ricardo Lima',    45),
    ('Estruturas de Dados',             'ED004',  'Prof. Fernanda Costa',  60);

INSERT INTO atividade (titulo, descricao, tipo, data_entrega, valor_maximo, disciplina_id) VALUES
    ('Prova 1 - POO',             'Avaliação sobre conceitos de POO',          'PROVA',    '2026-07-15', 10.00, 1),
    ('Trabalho Final - BD',       'Modelagem e implementação de BD relacional','TRABALHO', '2026-08-20', 10.00, 2),
    ('Seminário - ES',            'Apresentação sobre metodologias ágeis',     'SEMINARIO','2026-07-10', 10.00, 3),
    ('Projeto de Estruturas',     'Implementação de árvore binária em Java',   'PROJETO',  '2026-08-01', 10.00, 4),
    ('Prova 1 - Banco de Dados',  'Avaliação sobre SQL e modelagem ER',        'PROVA',    '2026-07-22', 10.00, 2);

INSERT INTO nota (valor, observacao, aluno_id, atividade_id) VALUES
    (8.50,  NULL,                    1, 1),
    (7.00,  'Bom desempenho',        2, 1),
    (9.00,  NULL,                    3, 1),
    (6.50,  'Precisa melhorar',      4, 2),
    (10.00, 'Excelente trabalho',    5, 2),
    (8.00,  NULL,                    1, 3),
    (7.50,  NULL,                    2, 4);

-- =============================================================
-- FIM DO SCRIPT
-- =============================================================
