package labyrinthe.vue;

import javafx.scene.Node;
import javafx.scene.input.KeyEvent;

/**
 * Utilitaires pour brancher un EventHandler sur la scène associée à un noeud
 * et centraliser la gestion du focus/clavier pour les vues JavaFX.
 */
public final class KeyEventUtils {
    private KeyEventUtils() {}

    public static void bindSceneKeyHandler(Node node, javafx.event.EventHandler<KeyEvent> sceneKeyHandler) {
        if (node == null || sceneKeyHandler == null) return;
        node.setFocusTraversable(true);
        node.sceneProperty().addListener((obs, oldS, newS) -> {
            if (oldS != null) oldS.removeEventFilter(KeyEvent.KEY_PRESSED, sceneKeyHandler);
            if (newS != null) {
                newS.addEventFilter(KeyEvent.KEY_PRESSED, sceneKeyHandler);
                javafx.application.Platform.runLater(node::requestFocus);
            }
        });
    }
}

