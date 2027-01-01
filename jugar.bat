@echo off
rem Doble clic para jugar. Solo hace falta tener Java 17 o mas nuevo
title Star Wars: Codigos Secretos
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo Necesitas Java 17 o mas nuevo: https://adoptium.net
  pause
  exit /b 1
)
javac -encoding UTF-8 -d salida star_wars\*.java
if errorlevel 1 (
  pause
  exit /b 1
)
java -cp salida star_wars.Star_wars %*
pause
