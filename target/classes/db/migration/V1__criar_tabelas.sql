CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    setor VARCHAR(100) NOT NULL
);

CREATE TABLE tecnicos (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    especialidade VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE chamados (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,
    status VARCHAR(30) NOT NULL,
    prioridade VARCHAR(20) NOT NULL,
    solucao TEXT,
    data_abertura TIMESTAMP NOT NULL,
    data_atendimento TIMESTAMP,
    data_conclusao TIMESTAMP,
    usuario_id BIGINT NOT NULL REFERENCES usuarios(id),
    tecnico_id BIGINT REFERENCES tecnicos(id)
);
