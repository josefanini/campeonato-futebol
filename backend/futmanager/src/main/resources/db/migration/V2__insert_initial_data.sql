-- V2__insert_initial_data.sql
-- Este script insere dados iniciais nas tabelas, usando nomes no plural e colunas corretas.

-- IMPORTANTE: Para testes de desenvolvimento, é comum querer limpar e reiniciar os IDs.
-- Descomente as linhas abaixo SE VOCÊ QUISER RESETAR O BANCO DE DADOS EM CADA INICIALIZAÇÃO.
-- Para produção, NÃO use DELETE sem um plano de backup e migração adequado!
--DELETE FROM resultados;
--DELETE FROM partidas;
--DELETE FROM jogadores;
--DELETE FROM time_campeonato; -- Primeiro a tabela de junção
--DELETE FROM times;
--DELETE FROM estadios;
--DELETE FROM campeonatos;

-- Reinicia as sequências de ID (específico para H2, garante IDs começando do 1 após DELETE)
--ALTER SEQUENCE campeonatos_id_seq RESTART WITH 1;
--ALTER SEQUENCE estadios_id_seq RESTART WITH 1;
--ALTER SEQUENCE times_id_seq RESTART WITH 1;
--ALTER SEQUENCE jogadores_id_seq RESTART WITH 1;
--ALTER SEQUENCE partidas_id_seq RESTART WITH 1;
--ALTER SEQUENCE resultados_id_seq RESTART WITH 1;

-- V2__insert_initial_data.sql

-- 1. Inserir Estadios
INSERT INTO estadios (nome, cidade, estado, capacidade) VALUES
('Maracanã', 'Rio de Janeiro', 'RJ', 78838),
('Arena Corinthians', 'São Paulo', 'SP', 49205),
('Mineirão', 'Belo Horizonte', 'MG', 61927),
('Arena do Grêmio', 'Porto Alegre', 'RS', 55662),
('Allianz Parque', 'São Paulo', 'SP', 43713);

-- 2. Inserir Times
INSERT INTO times (nome, abreviacao, fundacao, cidade, estado, estadio_id) VALUES
('Clube de Regatas do Flamengo', 'FLA', '1895-11-15', 'Rio de Janeiro', 'RJ', 1), -- Maracanã
('Sport Club Corinthians Paulista', 'COR', '1910-09-01', 'São Paulo', 'SP', 2), -- Arena Corinthians
('Clube Atlético Mineiro', 'CAM', '1908-03-25', 'Belo Horizonte', 'MG', 3), -- Mineirão
('Grêmio Foot-Ball Porto Alegrense', 'GRE', '1903-09-15', 'Porto Alegre', 'RS', 4), -- Arena do Grêmio
('Sociedade Esportiva Palmeiras', 'PAL', '1914-08-26', 'São Paulo', 'SP', 5), -- Allianz Parque
('São Paulo Futebol Clube', 'SAO', '1930-01-25', 'São Paulo', 'SP', NULL); -- Exemplo de time sem estádio_id inicial

-- 3. Inserir Campeonatos
INSERT INTO campeonatos (nome, ano) VALUES
('Campeonato Brasileiro Série A', 2024),
('Copa do Brasil', 2024),
('Copa Libertadores', 2024);

-- 4. Inserir Jogadores
-- O ID do time_id deve corresponder a um ID existente na tabela 'times' ou ser NULL
-- Adicionando a coluna 'posicao'
--INSERT INTO jogadores (nome, data_nascimento, genero, altura, nacionalidade, time_id, posicao) VALUES
--('Gabriel Barbosa', '1996-08-30', 'Masculino', 1.78, 'Brasileiro', 1, 'Atacante'), -- Flamengo
--('Arrascaeta', '1994-06-01', 'Masculino', 1.74, 'Uruguaio', 1, 'Meio-campo'),
--('Cássio', '1987-09-29', 'Masculino', 1.95, 'Brasileiro', 2, 'Goleiro'),
--('Renato Augusto', '1988-02-08', 'Masculino', 1.86, 'Brasileiro', 2, 'Meio-campo'),
--('Hulk', '1986-07-25', 'Masculino', 1.80, 'Brasileiro', 3, 'Atacante'),
--('Paulinho', '2000-07-15', 'Masculino', 1.76, 'Brasileiro', 3, 'Atacante'),
--('Luis Suárez', '1987-01-24', 'Masculino', 1.82, 'Uruguaio', 4, 'Atacante'),
--('Villasanti', '1997-01-24', 'Masculino', 1.76, 'Paraguaio', 4, 'Meio-campo'),
--('Raphael Veiga', '1995-06-19', 'Masculino', 1.77, 'Brasileiro', 5, 'Meio-campo'),
--('Endrick', '2006-07-21', 'Masculino', 1.73, 'Brasileiro', 5, 'Atacante'),
--('Lucas Moura', '1992-08-13', 'Masculino', 1.72, 'Brasileiro', 6, 'Atacante');

-- 5. Inserir Partidas
-- Use IDs de times, estádios e campeonatos existentes
INSERT INTO partidas (data, hora, time_mandante_id, time_visitante_id, estadio_id, campeonato_id) VALUES
('2024-08-10', '19:00:00', 1, 2, 1, 1), -- Flamengo x Corinthians, Maracanã, Brasileirão
('2024-08-11', '16:00:00', 3, 5, 3, 1), -- Atlético-MG x Palmeiras, Mineirão, Brasileirão
('2024-08-12', '21:30:00', 4, 6, 4, 2); -- Grêmio x São Paulo, Arena do Grêmio, Copa do Brasil

-- 6. Inserir Resultados (opcional, pode ser preenchido após a partida)
-- O partida_id deve corresponder a um ID existente na tabela 'partidas'
INSERT INTO resultados (partida_id, num_gols_mandante, num_gols_visitante) VALUES
(1, 2, 1),
(2, 0, 0);
