@echo off
title Ejecutar Aplicacion Gimnasio (JavaFX + MySQL)

REM ================================
REM CONFIGURACIONES DEL PROYECTO
REM ================================

REM Ruta del SDK de JavaFX
set "JAVA_FX=C:\javafx-sdk-25.0.1\lib"

REM Carpeta que contiene mysql-connector-j-8.0.33.jar
set "LIB=lib\mysql-connector-j-8.0.33.jar"

REM Carpeta donde se guardarán las clases compiladas
set "OUT=out"

REM Carpeta con archivos fuente
set "SRC=src"

echo ===============================================
echo     COMPILANDO PROYECTO GIMNASIO...
echo ===============================================

REM Creamos la carpeta OUT si no existe
if not exist %OUT% mkdir %OUT%

REM Compilar todos los .java del proyecto
javac ^
 --module-path "%JAVA_FX%" ^
 --add-modules javafx.controls,javafx.fxml ^
 -cp "%LIB%;%OUT%" ^
 -d %OUT% ^
 %SRC%\app\Main.java

IF %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ ERROR: Falló la compilación. Revisa los mensajes arriba.
    pause
    exit /b
)

echo.
echo ===============================================
echo     ✔ COMPILACION EXITOSA
echo ===============================================

echo.
echo ===============================================
echo    EJECUTANDO APLICACION...
echo ===============================================

java ^
 --module-path "%JAVA_FX%" ^
 --add-modules javafx.controls,javafx.fxml ^
 -cp "%LIB%;%OUT%" ^
 app.Main

echo.
pause
