#!/bin/bash

# Este script inicia o backend com Docker Compose e o frontend com npm.
# Deve ser executado a partir da pasta raiz do projeto (campeonato-futebol).

# --- Parte do Backend ---
echo "Iniciando o backend com Docker Compose..."

# Navega para a pasta do backend
cd backend/futmanager || { echo "Pasta 'backend' não encontrada. Abortando."; exit 1; }
docker compose up --build  || { echo "Falha ao iniciar o Docker Compose. Verifique se o Docker está em execução."; exit 1; }

echo "Backend iniciado. Aguardando 10 segundos para inicializar..."
sleep 10

# --- Parte do Frontend ---
echo "Iniciando o frontend com npm..."

# Retorna para a pasta raiz e navega para o frontend
cd ../frontend-futmanager || { echo "Pasta 'frontend-futmanager' não encontrada. Abortando."; exit 1; }
npm start || { echo "Falha ao iniciar o frontend. Verifique as dependências com 'npm install'."; exit 1; }

echo "Frontend iniciado com sucesso."






