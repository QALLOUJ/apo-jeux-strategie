# 🎮 Moteur de Jeux – Projet APO

<div align="center">

**Tic-Tac-Toe • Tic-Tac-Toe 3D • Puissance 4**

Moteur de jeu générique en Java – Architecture orientée objet


</div>

---

## 📋 Table des matières
- [À propos](#à-propos)
- [Jeux implémentés](#jeux-implémentés)
- [Architecture](#architecture)
- [Fonctionnalités](#fonctionnalités)
- [Installation](#installation)
- [Utilisation](#utilisation)
- [Tests](#tests)
- [Auteurs](#auteurs)

---

## 🎯 À propos

Ce projet implémente un **moteur de jeu générique en Java** permettant de développer plusieurs jeux de stratégie au tour par tour. Réalisé dans un cadre académique (Polytech Lyon – 3A Informatique), il met en application les principes de la **programmation orientée objet** avec une architecture modulaire et extensible.

### Objectifs pédagogiques
- ✅ Maîtriser la conception orientée objet (OOP)
- ✅ Utiliser interfaces et classes abstraites pour la factorisation
- ✅ Implémenter plusieurs jeux sur une architecture commune
- ✅ Développer des tests unitaires robustes avec JUnit

---

## 🎲 Jeux implémentés

### 1. **Tic-Tac-Toe (2D)**
- Plateau : 3×3
- Objectif : Aligner 3 symboles (horizontal, vertical, diagonal)
- IA : Stratégique avec heuristiques

### 2. **Tic-Tac-Toe 3D**
- Plateau : 3×3×3 (3 niveaux)
- Objectif : Aligner 3 symboles en 3D (plans, profondeur, diagonales spatiales)
- IA : Détection avancée des alignements tridimensionnels

### 3. **Puissance 4**
- Plateau : 6×7
- Objectif : Aligner 4 symboles (horizontal, vertical, diagonal)
- Mécanique : Pions tombent par gravité
- IA : Stratégique avec recherche de profondeur 2

---

## 🏗️ Architecture

### Structure générale
```
src/main/java/
├── moteur/                    # Noyau générique
│   ├── Plateau               # Interface commune
│   ├── Position              # Abstraction des positions
│   ├── EtatJeu               # Gestion de l'état
│   ├── MoteurDeJeu           # Moteur abstrait
│   ├── Joueur                # Hiérarchie des joueurs
│   │   ├── JoueurHumain
│   │   └── JoueurIA
│   └── StrategicIA           # Interface IA
├── tictactoe/                # Implémentation Tic-Tac-Toe 2D
├── tictactoe3d/              # Implémentation Tic-Tac-Toe 3D
└── puissancequatre/          # Implémentation Puissance 4

src/test/java/                # Tests unitaires JUnit
```

### Principes SOLID appliqués
- **Single Responsibility** : Chaque classe a une responsabilité unique
- **Open/Closed** : Architecture ouverte à l'extension
- **Liskov Substitution** : Hiérarchies bien définies
- **Dependency Inversion** : Utilisation d'interfaces

---

## ⚡ Fonctionnalités principales

### 🎮 Gameplay
- ✅ Sélection du jeu (menu interactif)
- ✅ Modes de jeu : Joueur vs Joueur, Joueur vs IA, Jeu à distance
- ✅ Confirmation des coups (aperçu avant validation)
- ✅ Validation automatique des positions
- ✅ Détection de victoire et match nul

### 🤖 Intelligence Artificielle
- Stratégie 4 niveaux :
  1. **Priorité 1** : Chercher une victoire immédiate
  2. **Priorité 2** : Bloquer la victoire de l'adversaire
  3. **Priorité 3** : Occuper le centre (position stratégique)
  4. **Priorité 4** : Choisir une position aléatoire


### 💾 Sauvegarde & Gestion
- ✅ Sauvegarde/Reprise de parties (sérialisation Java)
- ✅ Parties successives avec score global
- ✅ Alternance du joueur qui commence

### 🎨 Affichage terminal
- Plateau normal
- Aperçu du coup (surbrillance : `>X<`)
- Positions gagnantes mises en évidence : `(X)`

### 🌐 Mode réseau
- Architecture client/serveur TCP
- Un joueur héberge (serveur), l'autre rejoint (client)
- Communication via ObjectStreams sérialisés

---

## 📦 Installation

### Prérequis
- Java 21 ou supérieur
- Apache Maven 3.8+
- Git

### Cloner le projet
```bash
git clone https://github.com/PolytechLyon/apo-projet-25-26-3a-chafae-nouha-ashley.git jeu-apo
cd jeu-apo
```

### Compilation
```bash
mvn clean compile
```

### Générer le JAR
```bash
mvn clean package
```

---

## 🚀 Utilisation

### Lancer l'application
```bash
mvn exec:java  
```

Ou directement avec le JAR :
```bash
java -jar target/moteur-jeu-apo-1.0.jar
```

### Exemple de gameplay
```
╔════════════════════════════════════════╗
║   BIENVENUE AUX JEUX DE SOCIÉTÉ !      ║
╚════════════════════════════════════════╝
Choisissez un jeu :
1. Tic-Tac-Toe
2. Puissance-Quatre
3. Tic-Tac-Toe 3D
Votre choix (1 / 2 / 3) : 1

Mode de jeu :
1. Joueur vs Joueur
2. Joueur vs IA
3. Joueur à distance
Votre choix : 1

Nom du Joueur 1 : Nouha
Nom du Joueur 2 : Ashley

Voulez-vous enchaîner plusieurs parties ? (Entrée = Oui)
c
=== Partie 1 / 1 ===
Nouha (X) commence !

| 1 2 3 |
| 4 5 6 |
| 7 8 9 |

Joueur Nouha, entrez votre coup : 1

Aperçu du coup proposé :
| >X<  2   3  |
|  4   5   6  |
|  7   8   9  |

Confirmez-vous votre coup ? (Entrée = oui/Autre + Entrée = Non)
✓ Coup joué !
```

---

## 🧪 Tests

### Lancer tous les tests
```bash
mvn clean test
```

### Couverture des tests
| Classe | Tests |
|--------|-------|
| `PlateauTicTacToe` | Validité, placement, victoire |
| `PlateauTicTacToe3D` | Alignements 3D, diagonales spatiales |
| `PlateauPuissanceQuatre` | Gravité, colonnes pleines |
| `MoteurTicTacToe` | Flux de jeu, états |

**Résultat** : ✅ Tous les tests passent

---

## 🔧 Technologies

| Technologie | Version | Utilisation |
|------------|---------|------------|
| Java | 21 | Langage principal |
| Maven | 3.8+ | Build et gestion dépendances |
| JUnit | 5 | Framework de test |
| Git | Latest | Contrôle de version |
| IntelliJ IDEA | Latest | IDE de développement |

---

---

## 👥 Auteurs

| Nom | GITHUB|
|-----|------|
| **Chafae Qallouj** | [GitHub](https://github.com/QALLOUJ) |
| **Ashley Padayodi**|[GitHub](https://github.com/ednashley) |
| **Nouha Meqdad** |  [GitHub](https://github.com/nouha-20)|

---



## 🎓 Contexte académique

**École** : Polytech Lyon  [Polytech Lyon]](https://polytech.univ-lyon1.fr/)
**Année** : 3A Informatique  
**Module** : APO (Programmation Orientée Objet)  
**Date** : Janvier 2026  

Ce projet a été réalisé à titre pédagogique pour mettre en pratique les concepts de POO.

---

## 🚀 Améliorations futures

- [ ] Interface graphique (JavaFX / Swing)
- [ ] IA Minimax avec profondeur paramétrable
- [ ] Serveur centralisé pour multijoueur réseau
- [ ] Timer pour les parties
- [ ] Classement global des joueurs 
- [ ] Nouveaux jeux (jeu de dames, go)
  

---

## 📧 Support

Pour toute question ou suggestion, contactez les auteurs ou ouvrez une **issue** sur GitHub.

---

<div align="center">

**Projet réalisé avec ❤️ pour l'apprentissage de la POO**

Merci de votre intérêt ! 🎮

</div>
