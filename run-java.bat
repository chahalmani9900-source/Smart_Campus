@echo off
cd /d "%~dp0"
if not exist "lib\mysql-connector-j-9.4.0.jar" (
  echo MySQL Connector/J not found. Put mysql-connector-j-9.4.0.jar inside the lib folder.
  pause
  exit /b 1
)
if exist out rmdir /s /q out
mkdir out
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -cp "lib\*" -d out @sources.txt
if errorlevel 1 (
  echo.
  echo Compilation failed. Check the errors above.
  del sources.txt
  pause
  exit /b 1
)
del sources.txt
java -cp "out;lib\*" com.smartcampus.main.Main
pause
