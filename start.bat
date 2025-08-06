@echo off
REM Este script inicia o backend com Docker Compose e o frontend com npm.
REM Deve ser executado a partir da pasta raiz do projeto (campeonato-futebol).

REM --- Parte do Backend ---
echo Iniciando o backend com Docker Compose...

REM Navega para a pasta do backend
cd backend
if %errorlevel% neq 0 goto :error_backend
start docker compose up --build -d

echo Backend iniciado. Aguardando 10 segundos para inicializar...
timeout /t 10

REM --- Parte do Frontend ---
echo Iniciando o frontend com npm...

REM Navega para a pasta do frontend
cd ..\frontend-futmanager
if %errorlevel% neq 0 goto :error_frontend
npm start
goto :eof

:error_backend
echo Erro: Pasta 'backend' nao encontrada ou falha ao iniciar o Docker Compose.
pause
exit /b 1

:error_frontend
echo Erro: Pasta 'frontend-futmanager' nao encontrada ou falha ao iniciar o npm.
pause
exit /b 1


