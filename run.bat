@echo off
echo =========================================
echo 1. Executando o Benchmark Java com Gradle...
echo =========================================
:: Usamos 'call' para que o script nao feche se o gradlew terminar
call gradlew run

if %errorlevel% neq 0 (
    echo.
    echo Erro na execucao do Gradle! Abortando.
    pause
    exit /b %errorlevel%
)

echo.
echo =========================================
echo 2. Ativando o ambiente virtual Python (venv)...
echo =========================================
if not exist venv\Scripts\activate.bat (
    echo.
    echo ERRO: Ambiente virtual 'venv' nao encontrado!
    echo Verifique se a pasta se chama 'venv' e esta na raiz do projeto.
    pause
    exit /b 1
)
call venv\Scripts\activate.bat

echo.
echo =========================================
echo 3. Gerando animacoes com Python...
echo =========================================
python animacao.py

echo.
echo =========================================
echo Processo finalizado com sucesso! Desativando venv...
echo =========================================
call deactivate
pause