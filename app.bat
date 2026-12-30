@echo off
cd /d "%~dp0"
del /S /Q *.class >nul 2>&1
javac -encoding UTF-8 Start.java
if errorlevel 1 (
    pause
    exit /b 1
)
java Start
