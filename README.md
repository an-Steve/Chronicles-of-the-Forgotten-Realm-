# Chronicles of the Forgotten Realm 🐉⚔️

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat&logo=java)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Active-success.svg)]()

> Un RPG textuel épique développé en Java avec un système de combat avancé, exploration de zones interconnectées, et progression du personnage.

![Game Banner](https://img.shields.io/badge/Genre-RPG%20Textuel-blueviolet?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Cross--Platform-lightgrey?style=for-the-badge)

---

##  Table des Matières

- [À Propos](#-à-propos)
- [Fonctionnalités](#-fonctionnalités)
- [Captures d'écran](#-captures-décran)
- [Installation](#-installation)
- [Utilisation](#-utilisation)
- [Gameplay](#-gameplay)
- [Architecture](#-architecture)
- [Technologies](#-technologies)
- [Roadmap](#-roadmap)
- [Contribuer](#-contribuer)
- [License](#-license)
- [Contact](#-contact)

---

##  À Propos

**Chronicles of the Forgotten Realm** est un jeu de rôle textuel développé en Java pur, sans dépendances externes. Le jeu propose une expérience RPG complète avec :

- **4 classes jouables** avec compétences uniques
- **7 zones interconnectées** à explorer
- **Système de combat tactique** au tour par tour
- **Progression RPG** avec XP, niveaux et équipement
- **Boss épiques** et objets légendaires
- **Architecture MVC** propre et extensible

Le projet a été conçu comme un projet éducatif démontrant les bonnes pratiques de programmation orientée objet en Java.

---

##  Fonctionnalités

###  Système de Classes

| Classe | Spécialité | Compétence Spéciale |
|--------|-----------|---------------------|
| **Guerrier ⚔️** | Force & Résistance | Frappe Puissante (Force x4) |
| **Mage 🔮** | Magie Puissante | Boule de Feu (Intelligence x5) |
| **Voleur 🗡️** | Agilité & Critiques | Assassinat (70% chance, Agilité x6) |
| **Paladin ✨** | Équilibré & Soins | Lumière Divine (Dégâts + Soins) |

###  Système de Combat

- Combat au tour par tour stratégique
- 4 actions : Attaquer, Défendre, Utiliser objet, Compétence spéciale
- Système de coups critiques (15% chance)
- Calcul de dégâts avec variation aléatoire
- Possibilité de fuir (basée sur l'agilité)
- Barres de vie visuelles pour les ennemis

###  Monde du Jeu

```
Village de Lumière (Départ)
    ↓
Forêt Sombre ←→ Ruines Antiques
    ↓
Montagnes Glacées
    ↓
Château du Dragon (Boss Final)
```

**7 zones explorables :**
1. **Village de Lumière** - Zone de départ sécurisée avec marchand
2. **Forêt Sombre** - Gobelins et Loups (Niveau 1-3)
3. **Montagnes Glacées** - Orcs et Trolls (Niveau 4-6)
4. **Caverne Abandonnée** - Squelettes et trésors
5. **Ruines Antiques** - Excalibur légendaire cachée
6. **Donjon du Nécromancien** - Boss: Nécromancien Noir
7. **Château du Dragon** - Boss Final: Dragon Ancien

###  Système de Progression

- Gain d'XP après chaque combat
- Montée de niveau automatique
- Augmentation des stats (Force, Intelligence, Agilité, Constitution)
- Système d'équipement (armes et armures)
- Inventaire avec objets consommables
- Économie avec pièces d'or

###  Commerce

- Marchand au village
- Potions de soin et de mana
- Armes et armures améliorées
- Prix dynamiques

---

## 📸 Captures d'écran

### Écran de Titre
```
╔═══════════════════════════════════════════════════════════╗
║                                                           ║
║     ⚔️  CHRONICLES OF THE FORGOTTEN REALM ⚔️              ║
║                                                           ║
║            Un RPG Textuel Épique                          ║
║                                                           ║
╚═══════════════════════════════════════════════════════════╝
```

### Combat
```
⚔️  COMBAT COMMENCE ! ⚔️
Un Orc guerrier apparaît !

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Aragorn - PV: 120/120 | Mana: 30/50
Orc guerrier - PV: 70/70 [████████████████████]
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

--- Votre tour ---
1. Attaquer
2. Défendre
3. Utiliser objet
4. Compétence spéciale
5. Fuir
```

### Statistiques
```
=== Aragorn - Guerrier (Niv. 5) ===
PV: 180/180
Mana: 50/80
XP: 420/750

--- Stats ---
Force: 25
Intelligence: 13
Agilité: 16
Constitution: 20

Or: 245 pièces
Arme: Épée longue (+20 dégâts)
Armure: Armure en acier (+20 défense)
```

---

## 🚀 Installation

### Prérequis

- **Java JDK 11 ou supérieur**
- Un terminal (PowerShell, CMD, Bash, etc.)
- _(Optionnel)_ VS Code avec Extension Pack for Java

### Installation de Java

**Windows :**
```bash
# Téléchargez depuis :
https://www.oracle.com/java/technologies/downloads/
```

**Linux (Ubuntu/Debian) :**
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

**MacOS :**
```bash
brew install openjdk@17
```

### Cloner le Projet

```bash
git clone https://github.com/votre-username/chronicles-forgotten-realm.git
cd chronicles-forgotten-realm
```

---

## 🎯 Utilisation

### Méthode 1 : Scripts Automatiques

**Windows (PowerShell/CMD) :**
```bash
.\run.bat
```

**Linux/Mac :**
```bash
chmod +x run.sh
./run.sh
```

### Méthode 2 : Compilation Manuelle

```bash
cd src
javac Main.java models/*.java controllers/*.java services/*.java utils/*.java
java Main
```

### Méthode 3 : VS Code

1. Ouvrez le dossier dans VS Code
2. Ouvrez `src/Main.java`
3. Cliquez sur le bouton ▶️ **Run** en haut à droite
4. Ou appuyez sur **F5**

---

## 🎲 Gameplay

### Démarrage

1. **Créer votre personnage**
   - Choisissez un nom
   - Sélectionnez une classe (Guerrier, Mage, Voleur, Paladin)

2. **Explorer le monde**
   - Naviguez entre les zones
   - Combattez des ennemis
   - Trouvez des trésors

3. **Progresser**
   - Gagnez de l'XP et montez de niveau
   - Achetez de l'équipement
   - Améliorez vos statistiques

4. **Vaincre les Boss**
   - Nécromancien Noir (Niveau 7+)
   - Dragon Ancien (Niveau 10+)

### Conseils de Jeu

💡 **Pour débutants :**
- Explorez la Forêt Sombre pour gagner des niveaux
- Gardez toujours 2-3 potions dans votre inventaire
- Retournez au village pour vous reposer gratuitement
- Achetez de nouvelles armes dès que possible

⚔️ **Pour experts :**
- Utilisez la défense pour restaurer des PV pendant le combat
- Les compétences spéciales coûtent du mana mais font beaucoup de dégâts
- Excalibur se trouve dans les Ruines Antiques (10% de chance)
- N'affrontez pas les boss avant le niveau 7

---

## 🏗️ Architecture

Le projet suit une **architecture MVC (Model-View-Controller)** pour une meilleure organisation et maintenabilité.

```
rpg-game/
├── src/
│   ├── Main.java                    # Point d'entrée du programme
│   ├── models/                      # 📦 Modèles de données
│   │   ├── Personnage.java         # Classe du joueur
│   │   ├── Ennemi.java             # Ennemis et boss
│   │   ├── Item.java               # Objets consommables
│   │   ├── Arme.java               # Armes équipables
│   │   ├── Armure.java             # Armures équipables
│   │   └── Zone.java               # Zones du monde
│   ├── controllers/                 # 🎮 Contrôleurs
│   │   ├── GameController.java     # Boucle principale du jeu
│   │   └── CombatController.java   # Gestion des combats
│   ├── services/                    # 🔧 Services métier
│   │   └── MondeManager.java       # Gestion du monde et des zones
│   └── utils/                       # 🛠️ Utilitaires
│       └── Affichage.java          # Gestion de l'affichage console
├── run.sh                           # Script de lancement Linux/Mac
├── run.bat                          # Script de lancement Windows
└── README.md                        # Documentation
```

### Patterns Utilisés

- **Factory Pattern** : Création d'ennemis, objets et équipements
- **MVC Pattern** : Séparation Model-View-Controller
- **Singleton-like** : MondeManager gère l'état du monde
- **Strategy Pattern** : Compétences spéciales par classe

---

## 🛠️ Technologies

- **Langage** : Java 17+
- **Paradigme** : Programmation Orientée Objet (POO)
- **Architecture** : MVC (Model-View-Controller)
- **Interface** : Console/Terminal avec ANSI colors
- **Dépendances** : Aucune (Java pur)

### Concepts Java Utilisés

- Classes et héritage
- Encapsulation et polymorphisme
- Collections (List, Map)
- Enums et Switch expressions
- Factory methods
- Gestion des exceptions
- Scanner pour les entrées utilisateur

---

## 🗺️ Roadmap

### Version Actuelle : 1.0.0 

- [x] Système de combat complet
- [x] 4 classes jouables
- [x] 7 zones explorables
- [x] Boss et ennemis variés
- [x] Système d'inventaire
- [x] Progression et niveaux

### Version 1.1.0 (À venir) 

- [ ] Système de sauvegarde (JSON)
- [ ] Nouvelles classes (Archer, Druide)
- [ ] Plus de zones (Désert, Marais)
- [ ] Système de quêtes
- [ ] Compagnons IA

### Version 2.0.0 (Futur) 

- [ ] Interface graphique (JavaFX)
- [ ] Multijoueur local
- [ ] Mode difficulté (Easy/Normal/Hard)
- [ ] Système d'achievements
- [ ] Craft d'objets
- [ ] Musique et effets sonores

---

##  Contribuer

Les contributions sont les bienvenues ! Voici comment participer :

### Étapes pour Contribuer

1. **Fork** le projet
2. **Créez** votre branche (`git checkout -b feature/AmazingFeature`)
3. **Committez** vos changements (`git commit -m 'Add some AmazingFeature'`)
4. **Push** vers la branche (`git push origin feature/AmazingFeature`)
5. **Ouvrez** une Pull Request

### Idées de Contributions

- 🐛 Corriger des bugs
- ✨ Ajouter de nouvelles fonctionnalités
- 📝 Améliorer la documentation
- 🎨 Améliorer l'interface utilisateur
- 🌐 Ajouter des traductions
- ⚡ Optimiser les performances

### Guidelines

- Suivez les conventions de code Java
- Commentez votre code en français
- Testez vos modifications
- Mettez à jour la documentation si nécessaire

---

## 📊 Statistiques du Projet

- **Lignes de code** : ~2000+ lignes
- **Fichiers Java** : 12 classes
- **Patterns** : 4 design patterns
- **Documentation** : Complète avec 4 fichiers .md

---

## 📄 License

Ce projet est sous licence **MIT**. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

```
MIT License

Copyright (c) 2026 [Votre Nom]

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```

---

## 👤 Contact

**Votre Nom** - [@votre_twitter](https://twitter.com/votre_twitter) - votre.email@example.com

Lien du projet : [https://github.com/votre-username/chronicles-forgotten-realm](https://github.com/votre-username/chronicles-forgotten-realm)

---

## 🙏 Remerciements

- Inspiration : Jeux RPG classiques (Final Fantasy, Dragon Quest)
- Communauté Java pour les bonnes pratiques
- Tous les testeurs et contributeurs

---

## 📌 Notes

### Pour les Étudiants

Ce projet est idéal pour :
- Apprendre la POO en Java
- Comprendre l'architecture MVC
- Étudier les design patterns
- Projet de fin d'études / Portfolio

### Pour les Développeurs

Points d'intérêt technique :
- Architecture propre et modulaire
- Code bien commenté
- Extensibilité facile
- Pas de dépendances externes
- Bonne séparation des responsabilités

---

<div align="center">

### ⭐ Si vous aimez ce projet, n'hésitez pas à lui donner une étoile !

**Fait par ANTON NELCON Steve en Java**

[⬆ Retour en haut](#chronicles-of-the-forgotten-realm-)

</div>
