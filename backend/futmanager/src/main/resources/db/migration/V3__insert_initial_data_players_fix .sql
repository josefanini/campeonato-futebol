
-- 4. Inserir Jogadores
-- O ID do time_id deve corresponder a um ID existente na tabela 'times' ou ser NULL
-- Adicionando a coluna 'posicao'
INSERT INTO jogadores (nome, data_nascimento, genero, altura, nacionalidade, time_id, posicao) VALUES
('Gabriel Barbosa', '1996-08-30', 'Masculino', 1.78, 'Brasileiro', 1, 'Atacante'), -- Flamengo
('Arrascaeta', '1994-06-01', 'Masculino', 1.74, 'Uruguaio', 1, 'Meio-campo'),
('Cássio', '1987-09-29', 'Masculino', 1.95, 'Brasileiro', 2, 'Goleiro'),
('Renato Augusto', '1988-02-08', 'Masculino', 1.86, 'Brasileiro', 2, 'Meio-campo'),
('Hulk', '1986-07-25', 'Masculino', 1.80, 'Brasileiro', 3, 'Atacante'),
('Paulinho', '2000-07-15', 'Masculino', 1.76, 'Brasileiro', 3, 'Atacante'),
('Luis Suárez', '1987-01-24', 'Masculino', 1.82, 'Uruguaio', 4, 'Atacante'),
('Villasanti', '1997-01-24', 'Masculino', 1.76, 'Paraguaio', 4, 'Meio-campo'),
('Raphael Veiga', '1995-06-19', 'Masculino', 1.77, 'Brasileiro', 5, 'Meio-campo'),
('Endrick', '2006-07-21', 'Masculino', 1.73, 'Brasileiro', 5, 'Atacante'),
('Lucas Moura', '1992-08-13', 'Masculino', 1.72, 'Brasileiro', 6, 'Atacante');
