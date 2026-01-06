# 🎮 Moteur de Jeux – Projet APO

<div align="center">

**Tic-Tac-Toe • Tic-Tac-Toe 3D • Puissance 4**

Moteur de jeu générique en Java – Architecture orientée objet

[![Java](https://img.shields.io/badge/Java-21-orange?logo=java)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8-red?logo=apache-maven)](https://maven.apache.org/)
[![JUnit5](https://img.shields.io/badge/JUnit-5-green?logo=junit5)](https://junit.org/junit5/)
[![License](https://img.shields.io/badge/License-MIT-blue)](LICENSE)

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
- Recherche en profondeur 2 pour Puissance 4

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
git clone https://github.com/votre-username/moteur-jeu-apo.git
cd moteur-jeu-apo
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
mvn exec:java -Dexec.mainClass="apo.Main"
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

Nom du Joueur 1 : Alice
Nom du Joueur 2 : Bob

Voulez-vous enchaîner plusieurs parties ? (Entrée = Oui)

=== Partie 1 / 1 ===
Alice (X) commence !

| 1 2 3 |
| 4 5 6 |
| 7 8 9 |

Joueur Alice, entrez votre coup : 1

Aperçu du coup proposé :
| >X<  2   3  |
|  4   5   6  |
|  7   8   9  |

Confirmez-vous votre coup ? (Entrée = oui)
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

## 📊 Structure du projet
- **LOC** : ~3000 lignes de code
- **Tests** : 50+ cas de test unitaires
- **Javadoc** : Complète et générée

---

## 👥 Auteurs

| Nom | Rôle | Contact |
|-----|------|---------|
| **Chafae Qallouj** | Conception, Tests, Sauvegarde | [GitHub](https://github.com/QALLOUJ) |
| **Ashley Padayodi** | Architecture, Moteur, Réseau | - |
| **Nouha Meqdad** | IA, Diagrammes, Logique | - |

---

## 📝 Licence

Ce projet est sous licence **MIT**. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

---

## 🎓 Contexte académique

**École** : Polytech Lyon  
**Année** : 3A Informatique  
**Module** : APO (Programmation Orientée Objet)  
**Date** : Janvier 2026  

Ce projet a été réalisé à titre pédagogique pour mettre en pratique les concepts de POO.

---

## 🚀 Améliorations futures

- [ ] Interface graphique (JavaFX / Swing)
- [ ] IA Minimax avec profondeur paramétrable
- [ ] Serveur centralisé pour multijoueur réseau
- [ ] Sauvegarde persistante (base de données)
- [ ] Classement global des joueurs
- [ ] Nouveaux jeux (Échecs simplifié, Gomoku)
- [ ] Support d'autres langues

---

## 📧 Support

Pour toute question ou suggestion, contactez les auteurs ou ouvrez une **issue** sur GitHub.

---

<div align="center">

**Projet réalisé avec ❤️ pour l'apprentissage de la POO**

Merci de votre intérêt ! 🎮

</div>
