@echo off
echo =========================================
echo Entrando na pasta 'benchmark' e rodando o Java...
echo =========================================
cd benchmark

:: Chamamos o gradlew.bat de dentro da pasta do Java
call gradlew.bat run

if %errorlevel% neq 0 (
    echo.
    echo Erro na execucao do Gradle! Abortando.
    cd ..
    pause
    exit /b %errorlevel%
)

:: Volta para a pasta raiz
cd ..

echo.
echo =========================================
echo Entrando na pasta 'animation' e ativando venv...
echo =========================================
cd animation

if not exist .venv\Scripts\activate.bat (
    echo.
    echo ERRO: Ambiente virtual 'venv' nao encontrado dentro da pasta 'animation'!
    cd ..
    pause
    exit /b 1
)
call .venv\Scripts\activate.bat

echo.
echo =========================================
echo Gerando animacoes com Python...
echo =========================================
:: Executa o script Python (confirme se o nome do seu arquivo e animacao.py mesmo)
python main.py

echo.
echo =========================================
echo Processo finalizado com sucesso! Desativando venv...
echo =========================================
call deactivate

:: Volta para a pasta raiz no final de tudo
cd ..
pause