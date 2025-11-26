package labyrinthe.controlleur;

import javafx.scene.input.KeyEvent;
import labyrinthe.vue.LocalMazeView;

/**
 * Gère les raccourcis spécifiques à la vue locale (bascule, retour menu…) et les relaie vers {@link LocalMazeView}.
 */
public class LocalMazeController implements KeyController{
    private final LocalMazeView view;
    private final GameController gameController;

    /**
     * @param view vue locale affichée
     * @param gameController contrôleur possédant le modèle partagé
     */
    public LocalMazeController(LocalMazeView view, GameController gameController) {
        this.view = view;
        this.gameController = gameController;
    }

    /** Garantit que la vue locale récupère le focus après un clic pour continuer à recevoir les touches. */
    public void onMouseClicked() { view.requestFocus(); }

    @Override
    public void onKeyPressed(KeyEvent e) { view.handleKey(e); }

    /** Demande à la vue de repasser en affichage global (utile sur GameScreen). */
    public void onSwitchToGlobal() { view.switchToGlobal(); }

    /** Ouvre la popup de confirmation intégrée à la vue pour revenir au menu principal. */
    public void onBackToMenu() { view.askBackToMenu(); }
}
