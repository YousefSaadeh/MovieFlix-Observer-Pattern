@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
javac -d out src\main\java\movieflix\*.java
if errorlevel 1 exit /b 1
java -cp out movieflix.MovieFlixDemo
