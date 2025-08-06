HEAD
Desenvolvimento de uma API REST para um sistema de gerenciamento de campeonato de futebol
Este é um componente de formulário em React para adicionar novos jogadores a um sistema de gerenciamento de futebol. Ele se comunica com uma API de backend para persistir os dados e inclui lógica de tratamento de erros para exibir mensagens de validação.

Sobre o Projeto
O componente AdicionarJogadorForm.jsx é responsável por:

Carregar a lista de times de um backend para preencher um campo de seleção.

Coletar dados de um novo jogador, como nome, data de nascimento, posição, gênero, nacionalidade e altura.

Validar os dados do formulário e enviar uma requisição POST para o backend na URL http://localhost:8081/api/jogadores.

Exibir mensagens de erro de validação diretamente no formulário, caso o backend as retorne.

Pré-requisitos
Antes de executar este projeto, certifique-se de ter instalado:

Node.js e npm (ou yarn)

Docker e Docker Compose

Um servidor de backend que esteja em execução na porta 8081 e que forneça os endpoints /api/jogadores e /api/times.

Configuração e Execução
Para iniciar o projeto completo (backend e frontend), siga os passos abaixo:

Navegue até a pasta raiz do seu projeto (campeonato-futebol) no terminal.

Execute o script de inicialização apropriado para o seu sistema operacional:

No Linux ou macOS:

# Torne o script executável na primeira vez que for usar
chmod +x start.sh

# Execute o script para iniciar o projeto
./start.sh

No Windows:

# Execute o script diretamente
start.bat

O script se encarregará de iniciar o backend com Docker Compose e, em seguida, o frontend com o npm.

Funcionalidades do Formulário
Campos de Entrada: O formulário inclui campos obrigatórios para nome, dataNascimento, posicao, genero, nacionalidade e altura.

Seleção de Time: O campo "Time" é um dropdown que busca a lista de times do backend.

Validação de Erros: Se o backend retornar um erro de validação (status 400), o formulário tentará extrair as mensagens de erro e as exibirá abaixo de cada campo correspondente. Isso é feito através de uma expressão regular robusta que analisa a resposta do backend.

