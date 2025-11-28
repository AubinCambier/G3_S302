package labyrinthe.controlleur;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import labyrinthe.modele.EndlessSelectModel;
import labyrinthe.modele.PlayConfig;
import labyrinthe.modele.PlayConfig.MazeType;
import labyrinthe.modele.SaveSession;
import labyrinthe.modele.SceneUtils;
import labyrinthe.vue.EndlessSelectView;
import labyrinthe.vue.GameScreen;
import labyrinthe.vue.Menu;

/**
 * Contrôleur de l'écran Endless : synchronise le modèle {@link EndlessSelectModel},
 * met à jour la vue et gère les interactions clavier/souris (sélection, relance, lancement).
 */
public class EndlessSelectController implements KeyController {
    private final EndlessSelectView view;
    private final EndlessSelectModel model;

    /**
     * @param view composant graphique à mettre à jour
     * @param model source des configurations générées
     */
    public EndlessSelectController(EndlessSelectView view, EndlessSelectModel model) {
        this.view = view;
        this.model = model;
    }

    /** Initialise la vue avec les données issues du modèle et des stats session. */
    public void initialize() {
        updateHint();
        updateScore();
        updateRerollLabel();
        renderOptions();
    }

    /** Rappelée lors d'un clic pour redonner le focus clavier à la vue. */
    public void onMouseClicked() {
        view.requestFocus();
    }

    @Override
    public void onKeyPressed(KeyEvent e) {
        if (e.getCode() == KeyCode.ESCAPE) {
            backToMenu();
            e.consume();
            return;
        }
        if (e.getCode() == KeyCode.LEFT) {
            move(-1);
            e.consume();
            return;
        }
        if (e.getCode() == KeyCode.RIGHT) {
            move(1);
            e.consume();
            return;
        }
        if (e.getCode() == KeyCode.ENTER) {
            startGame();
            e.consume();
            return;
        }
        if (e.getCode() == KeyCode.R) {
            regenerate();
            e.consume();
        }
    }

    /** Déplace la sélection dans le modèle puis reflète le choix dans l’UI. */
    private void move(int dir) {
        model.moveSelection(dir);
        renderOptions();
    }

    /** Tente un reroll (si disponible), recrée les cartes et actualise les libellés d’aide. */
    private void regenerate() {
        if (!SaveSession.isEndlessRerollAvailable()) {
            view.rerollLabel.setText("Reroll déjà utilisé");
            return;
        }
        SaveSession.consumeEndlessReroll();
        model.regenerateOptions();
        updateHint();
        updateScore();
        updateRerollLabel();
        renderOptions();
    }

    /** Recrée complètement la rangée d’options dans la vue à partir du modèle. */
    private void renderOptions() {
        view.optionRow.getChildren().clear();
        PlayConfig[] opts = model.getOptions();
        for (int i = 0; i < opts.length; i++) {
            view.optionRow.getChildren().add(createOptionNode(opts[i], model.getSelectedIndex() == i));
        }
    }

    /**
     * Construit la tuile affichée pour une configuration donnée.
     *
     * @param cfg configuration à présenter
     * @param isSelected true si cette tuile correspond au curseur afin d'afficher l'indicateur
     */
    private VBox createOptionNode(PlayConfig cfg, boolean isSelected) {
        VBox node = new VBox(8);
        node.setAlignment(Pos.CENTER);
        node.getStyleClass().add("difficulty-slot");
        node.setPadding(new Insets(18));
        node.setMaxWidth(300);
        node.setPrefHeight(750);

        Label cursor = new Label(isSelected ? "▼" : " ");
        cursor.setStyle("-fx-font-size: 26px;");

        String modeLabel;
        if ("memory".equals(cfg.getDifficulty())) {
            modeLabel = "Memory Game";
        } else if (cfg.getStageStep() == 6) {
            modeLabel = "Vue gérérale avec brouillard";
        } else if (cfg.getStageStep() == 5) {
            modeLabel = "Vue local";
        } else if (cfg.getStageStep() == 4) {
            modeLabel = "Vue global";
        } else {
            modeLabel = "Vue générale";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(modeLabel).append("\n");
        if ("memory".equals(cfg.getDifficulty())) {
            sb.append("Mode Mémoire\n");
            sb.append("Taille: ").append(cfg.getWidth()).append("x").append(cfg.getHeight()).append("\n");
            sb.append("Mémorisez puis trouvez!");
        } else {
            sb.append("Type: ").append(cfg.getMazeType() == MazeType.PERFECT ? "Parfait" : "Aléatoire").append("\n");
            sb.append("Taille: ").append(cfg.getWidth()).append("x").append(cfg.getHeight()).append("\n");
            if (cfg.getMazeType() == MazeType.PERFECT) {
                sb.append("Distance: ").append(cfg.getMinDistance() == null ? "?" : cfg.getMinDistance()).append("\n");
            } else {
                sb.append("Murs: ").append(cfg.getWallPercent()).append("%").append("\n");
            }
            if ((cfg.getStageStep() == 5 || cfg.getStageStep() == 6) && cfg.getVisionRadius() != null) {
                sb.append("Vision: ").append(cfg.getVisionRadius()).append("\n");
            }
        }
        String title = sb.toString().trim();

        Label titleLbl = new Label(title);
        titleLbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        titleLbl.setWrapText(true);
        titleLbl.setMaxWidth(280);
        node.getChildren().addAll(cursor, titleLbl);
        return node;
    }

    /** Lance GameScreen avec la configuration sélectionnée et remplace la racine de scène. */
    private void startGame() {
        PlayConfig selected = model.getSelectedConfig();
        SaveSession.setConfig(selected);
        
        // Si c'est le mode memory, configurer SaveSession pour le mode memory
        if ("memory".equals(selected.getDifficulty())) {
            SaveSession.set(null, -1, new labyrinthe.modele.SaveManager(), labyrinthe.modele.GameProgressMode.MEMORY);
        } else {
            SaveSession.setProgressMode(labyrinthe.modele.GameProgressMode.PROGRESSION);
        }
        
        Stage s = (Stage) view.getScene().getWindow();
        GameScreen screen = new GameScreen(false);
        SceneUtils.replaceRoot(s, screen, view.getWidth(), view.getHeight());
    }

    /** Retourne au menu principal en réinstanciant la vue Menu sur la même scène. */
    private void backToMenu() {
        Stage s = (Stage) view.getScene().getWindow();
        Menu menu = new Menu(s, false);
        SceneUtils.replaceRoot(s, menu, view.getWidth(), view.getHeight());
    }

    /** Met à jour le libellé rappelant les raccourcis utilisables sur cet écran. */
    private void updateHint() {
        view.hintLabel.setText("←/→ pour sélectionner, Entrée pour lancer, Échap pour menu");
    }

    /** Remplace le score affiché par le compteur du modèle (labyrinthes terminés). */
    private void updateScore() {
        view.scoreLabel.setText("Terminés: " + model.getFinishedCount());
    }

    /** Ajuste le message de reroll selon que l’utilisateur a encore une relance disponible. */
    private void updateRerollLabel() {
        view.rerollLabel.setText(
                SaveSession.isEndlessRerollAvailable() ? "R: recharger (1 fois)" : "Plus de reroll disponible"
        );
    }
}
