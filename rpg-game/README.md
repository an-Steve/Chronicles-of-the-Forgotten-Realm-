# Chronicles of the Forgotten Realm 🐉⚔️

Un RPG textuel épique développé en Java avec un système de combat avancé, exploration de zones, et progression du personnage.

## 🎮 Fonctionnalités

### Système de Combat
- Combat au tour par tour stratégique
- 4 actions disponibles : Attaquer, Défendre, Utiliser objet, Compétence spéciale
- Système de coups critiques
- Boss avec statistiques renforcées
- Possibilité de fuir les combats

### Classes Jouables
- **Guerrier** ⚔️ : Maître de la force brute (+Force, +PV)
- **Mage** 🔮 : Utilisateur de magie puissante (+Intelligence, +Mana)
- **Voleur** 🗡️ : Expert en agilité (Coups critiques fréquents)
- **Paladin** ✨ : Guerrier sacré équilibré (Soins et dégâts)

### Système de Progression
- Gain d'XP et montée de niveau
- Augmentation automatique des stats
- Système d'équipement (armes et armures)
- Inventaire avec objets consommables

### Exploration
- 7 zones différentes à explorer
- Zones interconnectées formant un monde cohérent
- Marchands pour acheter équipement et potions
- Coffres au trésor avec objets rares
- Événements aléatoires

### Zones du Jeu
1. **Village de Lumière** - Point de départ sûr avec un marchand
2. **Forêt Sombre** - Ennemis basiques (Gobelins, Loups)
3. **Montagnes Glacées** - Ennemis avancés (Orcs, Trolls)
4. **Caverne Abandonnée** - Coffres au trésor et squelettes
5. **Ruines Antiques** - Excalibur y est cachée !
6. **Donjon du Nécromancien** - Boss : Nécromancien Noir
7. **Château du Dragon** - Boss final : Dragon Ancien

## 🚀 Installation et Lancement

### Prérequis
- Java JDK 11 ou supérieur
- Terminal/Console

### Compilation et Exécution

#### Sur Linux/Mac :
```bash
cd rpg-game
chmod +x run.sh
./run.sh
```

#### Sur Windows :
```bash
cd rpg-game
run.bat
```

#### Manuellement :
```bash
cd rpg-game/src
javac Main.java models/*.java controllers/*.java services/*.java utils/*.java
java Main
```

## 🎯 Comment Jouer

1. **Création du personnage** : Choisissez votre nom et votre classe
2. **Explorer** : Naviguez entre les différentes zones
3. **Combattre** : Affrontez des ennemis pour gagner XP et or
4. **Progresser** : Montez de niveau et améliorez votre équipement
5. **Marchands** : Achetez potions et équipement au village
6. **Se reposer** : Restaurez vos PV et Mana quand nécessaire
7. **Boss** : Affrontez les boss quand vous êtes prêt !

## 💡 Conseils

- Gardez toujours des potions dans votre inventaire
- Utilisez vos compétences spéciales au bon moment (coûtent du mana)
- Revenez au village pour vous reposer et acheter des objets
- Explorez toutes les zones pour trouver des trésors
- Les boss sont très difficiles, montez de niveau avant de les affronter
- La défense restaure des PV et réduit les dégâts reçus

## 🏗️ Architecture du Projet

```
rpg-game/
├── src/
│   ├── Main.java                    # Point d'entrée
│   ├── models/                      # Modèles de données
│   │   ├── Personnage.java         # Classe du joueur
│   │   ├── Ennemi.java             # Classe des ennemis
│   │   ├── Item.java               # Objets consommables
│   │   ├── Arme.java               # Armes équipables
│   │   ├── Armure.java             # Armures équipables
│   │   └── Zone.java               # Zones du monde
│   ├── controllers/                 # Contrôleurs du jeu
│   │   ├── GameController.java     # Contrôleur principal
│   │   └── CombatController.java   # Gestion des combats
│   ├── services/                    # Services métier
│   │   └── MondeManager.java       # Gestion du monde
│   └── utils/                       # Utilitaires
│       └── Affichage.java          # Gestion de l'affichage
└── README.md
```

## 🎨 Compétences Spéciales par Classe

- **Guerrier** : Frappe Puissante (Force x4 dégâts)
- **Mage** : Boule de Feu (Intelligence x5 dégâts magiques)
- **Voleur** : Assassinat (70% chance, Agilité x6 dégâts)
- **Paladin** : Lumière Divine (Dégâts + Soins)

## 🐛 Besoin d'aide ?

Utilisez la commande "5" dans le menu principal pour afficher l'aide en jeu.

## 📝 Notes de Développement

- Pattern MVC pour une architecture propre
- Factory Pattern pour la création d'objets
- Code modulaire et extensible
- Commentaires en français pour faciliter la compréhension

## 🎉 Amusez-vous bien !

Bonne aventure dans les Chronicles of the Forgotten Realm ! ⚔️🐉
