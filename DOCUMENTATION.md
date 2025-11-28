# Documentation des fichiers (MAZEIO)

Ce document récapitule chaque fichier source du projet, son rôle, les méthodes clés et son positionnement dans l’architecture MVC.

## Couche Contrôleur (`labyrinthe.controlleur`)

### DefaultGameController.java
- Rôle: Contrôleur principal du gameplay. Détient l’instance de `Game`, exécute les déplacements, déclenche la génération via `MazeBuilder`, notifie les vues (`GameObserver`), gère win/lose.
- Méthodes clés:
  - `generateGame(...)`: construit un labyrinthe selon la `PlayConfig` active.
  - `generateParentGame(...)`: initialise une partie parent (père/mère) et la vue locale correspondante.
  - `generateMemoryGame()`: lance la variante Memory (mémorisation puis recherche).
  - `moveUp/Down/Left/Right()`: applique un mouvement, vérifie victoires/états (Memory/Parent).
  - `addObserver/removeObserver/notify*()`: gestion des vues observatrices.
- MVC: Contrôleur (C). Pilote la logique du modèle et notifie les vues.

### DefaultMazeBuilder.java
- Rôle: Implémentation par défaut de `MazeBuilder` qui délègue à une stratégie (`MazeGeneratorFactory`) en fonction de la `PlayConfig`.
- Méthodes clés: `build(PlayConfig)`.
- MVC: Contrôleur (service technique côté C).

### DifficultySelectController.java
- Rôle: Pont clavier/souris pour `DifficultySelectView` (déplacement, validation, retour).
- Méthodes clés: `onKeyPressed(...)`, `onMove(...)`, `onStart()`, `onBack()`.
- MVC: Contrôleur (C) lié à une vue.

### EndlessSelectController.java
- Rôle: Gère le carrousel du mode Endless (sélection d’options), navigation et validation.
- Méthodes clés: `onKeyPressed(...)`, `regenerate()`, `startGame()`.
- MVC: Contrôleur (C) lié à une vue.

### GameController.java / GameObserver.java
- Rôle: Interfaces d’abstraction. `GameController` expose les opérations sur le jeu; `GameObserver` permet aux vues de s’abonner aux événements.
- MVC: Contrats de la couche Contrôleur (C) et liaison avec V.

### GameScreenController.java
- Rôle: Contrôleur de la scène principale de jeu (`GameScreen`). Récupère les saisies du formulaire (mode libre), déclenche la génération.
- Méthodes clés: `onGenerate()`, `onKeyPressed(...)`.
- MVC: Contrôleur (C) de vue.

### GameSessionContext.java / StaticGameSessionContext.java
- Rôle: Accès au contexte de session (sauvegarde/config) sans dépendance directe au singleton.
- MVC: Service côté Contrôleur.

### KeyController.java
- Rôle: Interface (correctif orthographe) pour les petits contrôleurs gérant les touches clavier.
- MVC: Contrat Contrôleur.

### LocalMazeController.java / MazeViewController.java / LocalMazeParentViewController.java
- Rôle: Gestion fine des touches et focus pour `LocalMazeView`, `MazeView` et `LocalMazeParentView`.
- Méthodes clés: `onKeyPressed(...)`, `onMouseClicked()`.
- MVC: Contrôleur (C) lié à des vues spécifiques.

### MazeBuilder.java
- Rôle: Abstraction de la construction de labyrinthe à partir d’une `PlayConfig`.
- MVC: Service côté Contrôleur (construction du modèle).

### MazeCanvas.java
- Rôle: Canvas de rendu (dessin walls/ground/joueur, global/local, fog-of-war, carte progressive).
- Méthodes clés: `draw(...)`, `drawLocal(...)`, setters de modes.
- MVC: Vue (V). Composant graphique.

### MenuController.java
- Rôle: Actions du menu principal (lancer mode libre/progressif/parent/memory/endless, quitter).
- MVC: Contrôleur (C).

### ParentModeController.java
- Rôle: Ancien contrôleur expérimental (désuet). Non utilisé dans le flux actuel.
- MVC: Contrôleur (legacy).

### ParentModeSelectController.java
- Rôle: Sélection du sous-mode Parent: `onFather()` (Père), `onMother()` (Mère), `onBack()`.
- MVC: Contrôleur (C) de la vue ParentSelection.

### SaveSlotController.java / WorldSelectController.java
- Rôle: Navigation clavier/souris sur les écrans de slots et de sélection de monde.
- MVC: Contrôleur (C).

---

## Couche Modèle (`labyrinthe.modele`)

### Game.java / GameBase.java / StandardGame.java
- Rôle: Abstraction du jeu (`Game`) et base commune (`GameBase`) pour chronos/états; `StandardGame` implémente la partie standard.
- Méthodes clés: gestion du timer, `getFormattedTime()`, `isFinished()`.
- MVC: Modèle (M).

### MemoryGame.java
- Rôle: Variante mémoire: 15s de mémorisation, puis phase de recherche limitée. Expose `isMemorizing()`, `isLost()` selon le temps.
- MVC: Modèle (M).

### ParentGame.java / MazeParent.java
- Rôle: Variante parent: le parent poursuit le bébé (ou variante mère où le bébé converge vers le parent). `MazeParent` encode la position de l’enfant comme “sortie”.
- Méthodes clés: `moveEnfant()` (heuristique mère vs aléatoire père), `setEnfantPosition(...)`.
- MVC: Modèle (M).

### Maze.java / Player.java / Position.java
- Rôle: Représentation du labyrinthe, du joueur et des positions; déplacement valide via `MoveValidator`.
- MVC: Modèle (M).

### MoveValidator.java
- Rôle: Contrat de validation des mouvements entre cases du labyrinthe.
- MVC: Modèle (M) – contrat.

### MazeGenerator.java / PerfectMazeGenerator.java / Random/PerfectMazeGeneratorStrategy.java / MazeGeneratorFactory.java
- Rôle: Génération de labyrinthes (parfait/aléatoire) via stratégies et factory.
- MVC: Modèle (M) ou service de domaine.

### PlayConfig.java / PlayConfigPresets.java
- Rôle: Paramètres de génération/affichage (taille, type, distance entrée-sortie, vision); presets par monde/difficulté.
- MVC: Modèle (M) – configuration.

### Save.java / SaveManager.java / SaveSession.java / GameProgressMode.java / Profil.java
- Rôle: Sauvegarde, gestion des slots/chemins, progression, profils, mode de progression (libre, progression, parent, memory, endless).
- MVC: Modèle (M) – persistance/métadonnées.

### AudioPlayer.java
- Rôle: Lecture de la musique de fond (play/stop/mute).
- MVC: Service transverse (M/V support).

### SceneUtils.java / ResourceUtils.java
- Rôle: Utilitaires pour la navigation (remplacement de root de scène) et chargement strict de ressources.
- MVC: Infrastructure – support à la vue.

---

## Couche Vue (`labyrinthe.vue`)

### Menu.java
- Rôle: Menu principal, style PS4: carrousel horizontal (Libre, Progressif, Parent, Memory, Endless, Quitter), navigation flèches/Entrée/souris.
- Méthodes clés: construction du carrousel, `performAction(...)`, focus clavier fiable.
- MVC: Vue (V).

### ParentModeSelectView.java
- Rôle: Sélecteur PS4-like pour sous-mode Parent (Mode Père / Mode Mère / Retour).
- Méthodes clés: construction des cartes, gestion du focus, navigation.
- MVC: Vue (V).

### GameScreen.java
- Rôle: Écran de jeu double vue (globale + locale). En mode libre: barre de paramètres compacte. En Memory: après 15s, affiche seulement la vue locale; à expiration: “GAME OVER” + retour menu.
- Méthodes clés: `attachGame(...)`, bascule Memory (vues), écoute clavier synchronisé.
- MVC: Vue (V).

### MazeView.java / LocalMazeView.java / LocalMazeParentView.java
- Rôle: Vues de rendu global/local; parent local. `LocalMazeView` affiche un chrono; “Victoire” et “Game Over” via `PopupOverlay`/`NavigationUtils`.
- Méthodes clés: `onGameCreated/moved/won(...)`, `switchToGlobal()`, rendu via `MazeCanvas`.
- MVC: Vue (V).

### DifficultySelectView.java / WorldSelectView.java / SaveSlotView.java / EndlessSelectView.java / ParentGameScreen.java
- Rôle: Vues de sélection (difficultés, mondes, slots, endless) et écran parent combiné.
- MVC: Vue (V).

### PopupOverlay.java
- Rôle: Popups modales simples (Info/Confirm/Prompt) cohérentes en plein écran; retour menu/monde.
- MVC: Vue (V) – overlay.

### NavigationUtils.java / ViewUtils.java / KeyEventUtils.java
- Rôle: Utilitaires Vue: transitions de victoire/navigation, fond/logo/styles partagés, branchement fiable des handlers clavier au niveau scène.
- MVC: Support Vue (V).

### WorldSelectView.fxml / WorldSelectFXMLController.java
- Rôle: Démo/squelette FXML du sélecteur de mondes; le flux principal utilise la version code “pure JavaFX”.
- MVC: Vue (V).

---

## Notes d’intégration
- Contrôleurs et vues communiquent via `GameObserver` (pattern observer) pour garder les deux vues synchronisées.
- `DefaultGameController` sépare la logique (M) et l’IHM (V) et permet d’injecter un `GameSessionContext` pour éviter les accès directs à des singletons.
- Le style PS4 du menu est factorisé et réutilisé (carrousel, focus, animation courte). Les images des cartes sont chargées via `ResourceUtils`/`getResource` avec fallback.
- En mode Parent, après victoire on revient au sélecteur Parent/Mère plutôt qu’au mode Progression.
- En Memory, la fin de chrono déclenche un écran “GAME OVER” et le retour au menu principal.


