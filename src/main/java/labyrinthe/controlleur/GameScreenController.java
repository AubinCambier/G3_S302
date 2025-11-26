package labyrinthe.controlleur;

import javafx.scene.input.KeyEvent;
import labyrinthe.vue.GameScreen;

/**
 * Sert de pont entre les entrées de {@link GameScreen} et le {@link GameController} qui pilote le labyrinthe.
 */
public class GameScreenController implements KeyController{
    private final GameScreen view;
    private final GameController gameController; // model controller

    /**
     * @param view composant UI de l'écran à double vue
     * @param gameController contrôleur partagé gérant le modèle
     */
    public GameScreenController(GameScreen view, GameController gameController) {
        this.view = view;
        this.gameController = gameController;
    }

    /**
     * Lit les champs du formulaire (mode libre ou config sauvegardée) et demande au
     * {@link GameController} de générer un nouveau labyrinthe, ce qui mettra à jour les deux vues.
     */
    public void onGenerate() {
        if (labyrinthe.modele.SaveSession.getProgressMode() == labyrinthe.modele.GameProgressMode.MEMORY) {
            if (gameController instanceof DefaultGameController dgc) {
                dgc.generateMemoryGame();
            }
            return;
        }

        labyrinthe.modele.PlayConfig cfg = labyrinthe.modele.SaveSession.getConfig();
        int w, h, pct;

        if (view.isFreeModeView()) {
            int typeIdx = view.getTypeIndex();
            boolean isPerfect = (typeIdx == 1);
            w = parseOrDefault(view.getWidthText(), 15);
            h = parseOrDefault(view.getHeightText(), 15);
            if (isPerfect) {
                int minDist = clamp(parseOrDefault(view.getMinDistText(), 10), 1, w * h);
                labyrinthe.modele.PlayConfig freeCfg = new labyrinthe.modele.PlayConfig(
                        0, "free", w, h,
                        labyrinthe.modele.PlayConfig.MazeType.PERFECT, null, minDist,
                        3, null
                );
                labyrinthe.modele.SaveSession.setConfig(freeCfg);
                pct = 0;
            } else {
                pct = clamp(parseOrDefault(view.getWallPctText(), 30), 0, 80);
                labyrinthe.modele.PlayConfig freeCfg = new labyrinthe.modele.PlayConfig(0, "free", w, h, pct, 3);
                labyrinthe.modele.SaveSession.setConfig(freeCfg);
            }
        } else if (cfg != null) {
            w = cfg.getWidth();
            h = cfg.getHeight();
            pct = cfg.getWallPercent();
        } else {
            w = 15; h = 15; pct = 30;
        }

        gameController.generateGame(w, h, pct);
    }

    /** Passe les raccourcis clavier à la vue pour qu'elle gère bascule globale/locale et menus. */
    public void onKeyPressed(KeyEvent e) { view.onKey(e); }

    /** Convertit le texte d'un champ en entier utilisable pour les dimensions affichées. */
    private int parseOrDefault(String s, int def) {
        try { return Integer.parseInt(s.trim()); } catch (Exception ex) { return def; }
    }
    /** Borne les valeurs utilisateur pour éviter des tailles non gérables côté vue. */
    private int clamp(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
}
