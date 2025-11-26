package labyrinthe.controlleur;

import javafx.scene.input.KeyEvent;
import labyrinthe.vue.WorldSelectView;

/**
 * Contrôleur léger pour {@link WorldSelectView}.
 */
public class WorldSelectController implements KeyController{
    private final WorldSelectView view;

    /** @param view vue gérant la logique de navigation */
    public WorldSelectController(WorldSelectView view) {
        this.view = view;
    }

    /** Garantit que le focus clavier reste sur la vue pour utiliser les flèches. */
    public void onMouseClicked() { view.requestFocus(); }

    /** Transmet les touches fléchées/Entrée à la vue qui mettra à jour les cartes. */
    public void onKeyPressed(KeyEvent e) { view.handleKey(e); }

    /** Sélectionne directement un monde lorsqu'une tuile est cliquée et met l'UI à jour. */
    public void onSelectWorld(int idx) { view.setSelectedWorld(idx); }

    /** Se déplace dans la rangée et rafraîchit l'indicateur actif. */
    public void onMove(int dir) { view.move(dir); }

    /** Valide le choix courant pour ouvrir la sélection de difficultés. */
    public void onConfirm() { view.confirm(); }

    /** Retourne à l'écran des slots de sauvegarde par l'intermédiaire de la vue. */
    public void onBack() { view.backToSaves(); }
}
