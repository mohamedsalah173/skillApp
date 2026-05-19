@echo off
REM Compilation and Run Script for Skill Development App
REM Windows Batch Script

echo ========================================
echo Building Skill Development App
echo ========================================

REM Create bin directory
if not exist bin mkdir bin

REM Download SQLite JDBC if not present
if not exist lib mkdir lib
if not exist lib\sqlite-jdbc-3.44.0.0.jar (
    echo Downloading SQLite JDBC driver...
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar', 'lib\sqlite-jdbc-3.44.0.0.jar')"
)

REM Compile Java source files
echo Compiling Java files...
javac -d bin -cp lib\* src\Main.java src\models\*.java src\services\*.java src\database\*.java src\ui\*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Run the application
echo Starting application...
java -cp bin;lib\* Main

pause

