# Guide d'utilisation pour VS Code 💻

## Installation des prérequis

### 1. Installer Java
Si Java n'est pas installé sur votre système :

**Windows :**
- Téléchargez Java JDK depuis : https://www.oracle.com/java/technologies/downloads/
- Installez et ajoutez Java au PATH

**Linux (Ubuntu/Debian) :**
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

**MacOS :**
```bash
brew install openjdk@17
```

### 2. Installer l'extension Java pour VS Code
1. Ouvrez VS Code
2. Allez dans Extensions (Ctrl+Shift+X)
3. Cherchez "Extension Pack for Java"
4. Installez l'extension officielle de Microsoft

## Ouvrir le projet

1. Ouvrez VS Code
2. File → Open Folder
3. Sélectionnez le dossier `rpg-game`

## Lancer le jeu depuis VS Code

### Méthode 1 : Via le terminal intégré

**Windows :**
```bash
cd src
javac Main.java models\*.java controllers\*.java services\*.java utils\*.java
java Main
```

**Linux/Mac :**
```bash
cd src
javac Main.java models/*.java controllers/*.java services/*.java utils/*.java
java Main
```

### Méthode 2 : Via les scripts
**Linux/Mac :**
```bash
./run.sh
```

**Windows :**
```bash
run.bat
```

### Méthode 3 : Bouton Run de VS Code
1. Ouvrez le fichier `Main.java`
2. Cliquez sur le bouton ▶️ "Run" en haut à droite
3. Ou pressez F5

## Structure du projet dans VS Code

```
rpg-game/
├── 📁 src/
│   ├── 📄 Main.java                 ← Point d'entrée (lancez ce fichier)
│   ├── 📁 models/                   ← Classes de données
│   ├── 📁 controllers/              ← Logique du jeu
│   ├── 📁 services/                 ← Services
│   └── 📁 utils/                    ← Utilitaires
├── 📄 README.md                     ← Documentation du jeu
├── 📄 GUIDE.md                      ← Ce fichier
├── 📄 run.sh                        ← Script Linux/Mac
└── 📄 run.bat                       ← Script Windows
```

## Raccourcis clavier VS Code utiles

- `Ctrl + ù` : Ouvrir/fermer le terminal
- `F5` : Lancer le programme en mode debug
- `Ctrl + Shift + B` : Build (compiler)
- `Ctrl + P` : Recherche rapide de fichiers
- `Ctrl + Shift + F` : Recherche dans tous les fichiers

## Dépannage

### "javac n'est pas reconnu"
→ Java n'est pas installé ou pas dans le PATH. Réinstallez Java et redémarrez VS Code.

### Extension Java ne détecte pas le projet
→ Redémarrez VS Code après l'installation de l'extension Java.

### Erreurs de compilation
→ Assurez-vous d'être dans le dossier `src` avant de compiler.

### Caractères bizarres dans le terminal
→ Changez l'encodage du terminal en UTF-8 :
  - Ouvrez les paramètres (Ctrl+,)
  - Cherchez "terminal encoding"
  - Définissez sur "utf8"

## Personnalisation

### Modifier les statistiques des ennemis
Éditez : `src/models/Ennemi.java`

### Ajouter des zones
Éditez : `src/services/MondeManager.java`

### Créer de nouveaux objets
Éditez : `src/models/Item.java`, `Arme.java`, ou `Armure.java`

### Modifier les classes jouables
Éditez : `src/models/Personnage.java` (méthode `initStatsParClasse`)

## Tips de développement Java dans VS Code

1. **Auto-complétion** : Tapez le début d'un mot et appuyez sur `Ctrl+Space`
2. **Voir la définition** : `F12` sur un nom de classe/méthode
3. **Renommer** : `F2` sur un élément pour le renommer partout
4. **Formater le code** : `Shift+Alt+F`
5. **Commenter/Décommenter** : `Ctrl+/`

## Prêt à jouer ? 🎮

Une fois tout installé, lancez simplement :
```bash
./run.sh    # Linux/Mac
run.bat     # Windows
```

Ou ouvrez `Main.java` et cliquez sur Run ▶️

Bonne aventure ! ⚔️🐉
