# Architecture SOLID de MAZEIO

Ce document explique comment le code applique (ou vise à appliquer) les principes SOLID.

## S — Single Responsibility Principle
- Chaque classe a une responsabilité claire:
  - Génération: `MazeGenerator` + stratégies (`PerfectMazeGenerator*`, `RandomMazeGeneratorStrategy`).
  - Jeu: `StandardGame`, `MemoryGame`, `ParentGame` gèrent uniquement l’état/chrono/ règles du mode.
  - Contrôle: `DefaultGameController` orchestre les mouvements et la génération, sans dessiner.
  - Vue: `MazeView`, `LocalMazeView`, `Menu`, etc., gèrent l’affichage et les entrées UI.
  - Persistance: `Save`, `SaveManager`, `SaveSession` encapsulent la progression/sauvegarde.
  - Navigation/UI utilitaires: `SceneUtils`, `ViewUtils`, `KeyEventUtils`, `NavigationUtils`.

## O — Open/Closed Principle
- Ajout de nouveaux générateurs de labyrinthe sans modifier le contrôleur:
  - `MazeGeneratorStrategy` + `MazeGeneratorFactory` permettent d’enregistrer de nouvelles stratégies.
- Nouveaux modes de jeu via implémentations de `Game` (`MemoryGame`, `ParentGame`) sans changer `StandardGame`.

## L — Liskov Substitution Principle
- Les sous‑types de `Game` (`StandardGame`, `MemoryGame`, `ParentGame`) respectent le contrat `Game`:
  - Chrono, `getFormattedTime()`, `isFinished()`, `startTimer()/stopTimer()`. Un substitut ne casse pas le flux du contrôleur.

## I — Interface Segregation Principle
- Interfaces fines:
  - `GameController` (contrats de déplacement et gestion du jeu),
  - `GameObserver` (événements de jeu),
  - `MazeBuilder` (construction de labyrinthe),
  - `MoveValidator` (validation d’un pas).
  - `KeyController` (contrôleurs clavier minimalistes par vue).

## D — Dependency Inversion Principle
- `DefaultGameController` dépend d’abstractions:
  - `MazeBuilder` (et non d’un générateur concret),
  - `GameSessionContext` (au lieu d’utiliser directement `SaveSession`),
  - `GameObserver` (au lieu d’une vue concrète).
- Les vues observent via `GameObserver` sans dépendre d’un `DefaultGameController` spécifique.

## Schéma d’ensemble
- UI (Vues) ←observe— Contrôleur —pilote→ Modèle
- Génération: `DefaultMazeBuilder` —> `MazeGeneratorFactory` —> stratégies.
- Persistance: `DefaultGameController` ← `GameSessionContext` → `SaveSession/SaveManager`.

## Bonnes pratiques notables
- Séparation claire des rôles (dessin/rendu vs logique).
- Styles et gestion du focus factorisés (`ViewUtils`, `KeyEventUtils`).
- Navigation centralisée pour éviter la duplication (`NavigationUtils`, `SceneUtils`).


