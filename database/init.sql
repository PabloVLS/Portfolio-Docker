CREATE TABLE IF NOT EXISTS desenvolvedores (
  id BIGSERIAL PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  habilidades TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS projetos (
  id BIGSERIAL PRIMARY KEY,
  desenvolvedor_id BIGINT NOT NULL,
  nome VARCHAR(120) NOT NULL,
  descricao TEXT,
  CONSTRAINT fk_projetos_desenvolvedor
    FOREIGN KEY (desenvolvedor_id) REFERENCES desenvolvedores(id)
    ON DELETE CASCADE
);
