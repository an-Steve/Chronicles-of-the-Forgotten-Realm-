#!/bin/bash

echo "═══════════════════════════════════════════════════════"
echo "  Compilation de Chronicles of the Forgotten Realm"
echo "═══════════════════════════════════════════════════════"

cd src

# Compilation
echo "Compilation en cours..."
javac Main.java models/*.java controllers/*.java services/*.java utils/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation réussie !"
    echo ""
    echo "═══════════════════════════════════════════════════════"
    echo "  Lancement du jeu..."
    echo "═══════════════════════════════════════════════════════"
    echo ""
    
    # Exécution
    java Main
    
    # Nettoyage des fichiers .class
    echo ""
    echo "Nettoyage des fichiers compilés..."
    find . -name "*.class" -type f -delete
    echo "✓ Terminé !"
else
    echo "✗ Erreur de compilation !"
    exit 1
fi
