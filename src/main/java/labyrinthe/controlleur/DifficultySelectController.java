package labyrinthe.controlleur;

import javafx.scene.input.KeyEvent;
import labyrinthe.vue.DifficultySelectView;

/**
 * Contrôleur léger pour {@link DifficultySelectView} : garde le focus clavier
 * et délègue à la vue les actions utilisateur (navigation, lancement, retour).
 */
public class DifficultySelectController implements KeyController{
    private final DifficultySelectView view;

    /** @param view vue portant la logique réelle */
    public DifficultySelectController(DifficultySelectView view) {
        this.view = view;
    }

    /**
     * Rappelée lors d'un clic afin de redonner le focus à la vue pour
     * que les touches fléchées continuent de fonctionner.
     */
    public void onMouseClicked() {
        view.requestFocus();
    }

    /**
     * Transmet l'événement brut pour que la vue décode les flèches/Entrée/Echap
     * et mette à jour l'affichage (sélection, validation, retour).
     */
    public void onKeyPressed(KeyEvent e) {
        view.handleKey(e);
    }

    /** Déplace explicitement la sélection d'une carte et rafraîchit les aperçus. */
    public void onMove(int dir) { view.move(dir); }
    /** Lance la partie avec la difficulté actuellement surlignée. */
    public void onStart() { view.startGame(); }
    /** Demande à la vue de revenir vers l'écran de sélection des mondes. */
    public void onBack() { view.backToWorlds(); }
}
