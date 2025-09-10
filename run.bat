@echo off
echo ========================================
echo   Hibernate MyBatis Lab
echo ========================================
echo.

echo Компилируем проект...
call mvn clean compile

if %errorlevel% neq 0 (
    echo.
    echo ❌ Ошибка компиляции!
    pause
    exit /b 1
)

echo ✅ Компиляция успешна!
echo.

echo Запускаем тест...
echo.
call mvn exec:java -Dexec.mainClass="org.example.lab.SetupAndTest"

echo.
echo ========================================
pause
