#!/bin/bash

# Este script inicia o backend com Docker Compose e o frontend com npm
# em terminais separados.
# Deve ser executado a partir da pasta raiz do projeto (campeonato-futebol).

# Obtém o diretório raiz do script (onde start.sh está localizado)
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" &> /dev/null && pwd )"
BACKEND_DIR="$SCRIPT_DIR/backend/futmanager"
FRONTEND_DIR="$SCRIPT_DIR/frontend-futmanager"

# --- Configuração de Terminal (ajuste conforme seu sistema) ---
# Para Linux (Ubuntu/Debian com GNOME Terminal):
# Se você usa outro terminal (ex: Konsole, xterm), substitua 'gnome-terminal' pelo comando apropriado.
# Removido '--tab' para abrir em nova janela.
TERMINAL_CMD="gnome-terminal"

# Para macOS (Terminal.app):
# Descomente a linha abaixo e comente a linha do Linux se estiver no macOS.
# TERMINAL_CMD="osascript -e 'tell application \"Terminal\" to do script \"%s\"'"

# Função para abrir um novo terminal e executar um comando
open_new_terminal() {
    local title="$1"
    local working_dir="$2"
    local command="$3"

    if [[ "$OSTYPE" == "linux-gnu"* ]]; then
        # Comando para Linux (GNOME Terminal)
        # Removido '--tab' para abrir uma nova janela
        "$TERMINAL_CMD" --title="$title" --working-directory="$working_dir" -- bash -c "$command; exec bash" &
    elif [[ "$OSTYPE" == "darwin"* ]]; then
        # Comando para macOS (Terminal.app)
        # Atenção: Este comando pode variar dependendo da versão do macOS e das configurações do Terminal.
        # A opção 'exec bash' é importante para manter a janela aberta após o comando.
        osascript -e "tell application \"Terminal\" to do script \"cd $working_dir && $command; exec bash\"" &
    else
        echo "Sistema operacional nao suportado para abrir novos terminais automaticamente."
        echo "Por favor, inicie o backend e o frontend manualmente em terminais separados."
        echo "Backend: cd $BACKEND_DIR && docker compose up --build"
        echo "Frontend: cd $FRONTEND_DIR && npm start"
        exit 1
    fi
}

# --- Parte do Backend ---
echo "Iniciando o backend em um novo terminal..."
# O diretório de trabalho para o backend é 'backend/futmanager'
open_new_terminal "Backend - FutManager" "$BACKEND_DIR" "docker compose up --build"

echo "Backend iniciado. Aguardando 10 segundos para inicializar..."
sleep 10 # Dá tempo para o backend subir antes do frontend tentar conectar

# --- Parte do Frontend ---
echo "Iniciando o frontend em um novo terminal..."
# O diretório de trabalho para o frontend é 'frontend-futmanager'
open_new_terminal "Frontend - FutManager" "$FRONTEND_DIR" "npm start"

echo "Scripts de inicializacao lancados. Verifique os novos terminais."
