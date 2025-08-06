#!/bin/bash

# Este script inicia o backend com Docker Compose e o frontend com npm
# em terminais separados.
# Deve ser executado a partir da pasta raiz do projeto (campeonato-futebol).

# Obtém o diretório raiz do script (onde start.sh está localizado)
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" &> /dev/null && pwd )"
BACKEND_DIR="$SCRIPT_DIR/backend/futmanager"
FRONTEND_DIR="$SCRIPT_DIR/frontend-futmanager"

echo "Diretório do Script: $SCRIPT_DIR"
echo "Diretório do Backend: $BACKEND_DIR"
echo "Diretório do Frontend: $FRONTEND_DIR"

# --- Parte do Backend ---
echo "Tentando iniciar o backend em um novo terminal..."
# Abre um novo terminal para o backend e executa o docker compose up --build.
# O 'exec bash' garante que o terminal permaneça aberto após o comando.
# O 'setsid' tenta desvincular o processo do terminal pai.
(setsid gnome-terminal --title="Backend - FutManager" --working-directory="$BACKEND_DIR" -- bash -c "docker compose up --build; exec bash") &

echo "Comando para backend lancado. Aguardando 10 segundos para inicializar..."
sleep 10 # Dá tempo para o backend subir antes do frontend tentar conectar

# --- Parte do Frontend ---
echo "Tentando iniciar o frontend em um novo terminal..."
# Abre um novo terminal para o frontend.
# O 'exec bash' garante que o terminal permaneça aberto após o comando.
# O 'setsid' tenta desvincular o processo do terminal pai.
(setsid gnome-terminal --title="Frontend - FutManager" --working-directory="$FRONTEND_DIR" -- bash -c "npm start; exec bash") &

echo "Scripts de inicializacao lancados. Verifique os novos terminais."
echo "Se os terminais nao aparecerem, verifique as configuracoes do seu ambiente ou se 'gnome-terminal' esta instalado."
