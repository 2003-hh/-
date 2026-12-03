@echo off
setlocal
set "IDEA_HOME=E:\software\IntelliJ IDEA 2024.1"
set "IDEA_JDK=%IDEA_HOME%\jbr"
if not exist "%IDEA_JDK%\bin\server\jvm.dll" exit /b 1
call "%IDEA_HOME%\bin\idea.bat" "%~dp0businessBackend"

