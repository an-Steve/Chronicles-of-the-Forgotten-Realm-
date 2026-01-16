@echo off
echo ═══════════════════════════════════════════════════════
echo   Compilation de Chronicles of the Forgotten Realm
echo ═══════════════════════════════════════════════════════

cd src

echo Compilation en cours...
javac Main.java models\*.java controllers\*.java services\*.java utils\*.java

if %ERRORLEVEL% EQU 0 (
    echo - Compilation reussie !
    echo.
    echo ═══════════════════════════════════════════════════════
    echo   Lancement du jeu...
    echo ═══════════════════════════════════════════════════════
    echo.
    
    java Main
    
    echo.
    echo Nettoyage des fichiers compiles...
    del /S /Q *.class 2>nul
    echo - Termine !
) else (
    echo x Erreur de compilation !
    pause
    exit /b 1
)

pause
